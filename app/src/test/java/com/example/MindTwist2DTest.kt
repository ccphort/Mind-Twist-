package com.example

import com.example.core.audio.GameAudioPlayer
import com.example.core.localization.StringsEn
import com.example.core.localization.StringsFa
import com.example.core.localization.formatNumber
import com.example.core.localization.stringsFor
import com.example.core.model.AppLanguage
import com.example.core.model.GameSettings
import com.example.core.model.InteractionKind
import com.example.core.model.LevelProgress
import com.example.core.model.PlayerProgress
import com.example.core.model.PuzzleMode
import com.example.data.ProgressStore
import com.example.game.logic.AttemptEvaluation
import com.example.game.logic.LevelCatalog
import com.example.game.logic.PuzzleEvaluator
import com.example.ui.viewmodel.MindTwistController
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

private class FakeProgressStore : ProgressStore {
    private val state = MutableStateFlow(
        PlayerProgress(
            coins = 60,
            levels = LevelCatalog.levels.associate { meta ->
                meta.id to LevelProgress(levelId = meta.id, unlocked = meta.id == 1)
            } + (LevelCatalog.DAILY_LEVEL_ID to LevelProgress(
                levelId = LevelCatalog.DAILY_LEVEL_ID,
                unlocked = true
            )),
            settings = GameSettings(language = AppLanguage.FA)
        )
    )

    override val progressFlow: Flow<PlayerProgress> = state.asStateFlow()

    override suspend fun setLanguage(language: AppLanguage) {
        state.value = state.value.copy(settings = state.value.settings.copy(language = language))
    }

    override suspend fun setSoundEnabled(enabled: Boolean) {
        state.value = state.value.copy(settings = state.value.settings.copy(soundEnabled = enabled))
    }

    override suspend fun setHapticsEnabled(enabled: Boolean) {
        state.value = state.value.copy(settings = state.value.settings.copy(hapticsEnabled = enabled))
    }

    override suspend fun recordLevelCompletion(
        levelId: Int,
        stars: Int,
        attempts: Int,
        coinsEarned: Int,
        dailyDayKey: String?
    ) {
        val current = state.value
        if (levelId == LevelCatalog.DAILY_LEVEL_ID && dailyDayKey != null) {
            val streak = if (current.dailyCompletedDay != dailyDayKey) current.dailyStreak + 1 else current.dailyStreak
            state.value = current.copy(
                coins = current.coins + coinsEarned,
                dailyCompletedDay = dailyDayKey,
                dailyStreak = streak
            )
            return
        }

        val updatedLevels = current.levels.toMutableMap()
        val prev = updatedLevels[levelId] ?: LevelProgress(levelId = levelId, unlocked = true)
        updatedLevels[levelId] = prev.copy(
            unlocked = true,
            completed = true,
            stars = maxOf(prev.stars, stars),
            bestAttempts = minOf(prev.bestAttempts ?: Int.MAX_VALUE, attempts)
        )
        val nextId = levelId + 1
        if (nextId <= LevelCatalog.levels.size) {
            val nextPrev = updatedLevels[nextId] ?: LevelProgress(levelId = nextId)
            updatedLevels[nextId] = nextPrev.copy(unlocked = true)
        }
        state.value = current.copy(
            coins = current.coins + coinsEarned,
            levels = updatedLevels
        )
    }

    override suspend fun unlockHint(levelId: Int, cost: Int): Boolean {
        val current = state.value
        val lvl = current.levels[levelId] ?: LevelProgress(levelId = levelId)
        if (lvl.hintUnlocked) return true
        if (current.coins < cost) return false
        val updated = current.levels.toMutableMap()
        updated[levelId] = lvl.copy(hintUnlocked = true)
        state.value = current.copy(coins = current.coins - cost, levels = updated)
        return true
    }

    override suspend fun resetProgress() {
        state.value = PlayerProgress(
            coins = 60,
            levels = LevelCatalog.levels.associate { meta ->
                meta.id to LevelProgress(levelId = meta.id, unlocked = meta.id == 1)
            },
            settings = state.value.settings
        )
    }
}

private class NoOpAudioPlayer : GameAudioPlayer {
    override var isEnabled: Boolean = true
    override fun playTap() {}
    override fun playGentleWrong() {}
    override fun playUnlock() {}
    override fun playVictory() {}
}

class MindTwist2DTest {

    @Test
    fun catalog_has_10_unique_levels_and_daily_with_valid_answers_and_bilingual_copy() {
        val levels = LevelCatalog.levels
        assertEquals(10, levels.size)
        assertEquals((1..10).toList(), levels.map { it.id })
        assertEquals(PuzzleMode.entries.toSet(), levels.map { it.mode }.toSet())

        val allPlayable = levels + LevelCatalog.dailyLevel
        allPlayable.forEach { level ->
            assertTrue(level.titleFa.isNotBlank())
            assertTrue(level.titleEn.isNotBlank())
            assertTrue(level.questionFa.isNotBlank())
            assertTrue(level.questionEn.isNotBlank())
            assertTrue(level.hintFa.isNotBlank())
            assertTrue(level.hintEn.isNotBlank())
            assertTrue(level.explanationFa.isNotBlank())
            assertTrue(level.explanationEn.isNotBlank())

            when (level.interactionKind) {
                InteractionKind.SCENE_HOTSPOTS -> {
                    assertTrue(level.hotspots.size >= 4)
                    assertTrue(
                        "Level ${level.id} correctId missing in hotspots",
                        level.hotspots.any { it.id == level.correctId }
                    )
                }
                InteractionKind.MULTIPLE_CHOICE -> {
                    assertEquals(4, level.choices.size)
                    assertTrue(
                        "Level ${level.id} correctId missing in choices",
                        level.choices.any { it.id == level.correctId }
                    )
                }
            }
        }
    }

    @Test
    fun evaluator_scores_all_10_levels_and_daily_challenge() {
        val allPlayable = LevelCatalog.levels + LevelCatalog.dailyLevel
        allPlayable.forEach { level ->
            val wrongId = when (level.interactionKind) {
                InteractionKind.SCENE_HOTSPOTS -> level.hotspots.first { it.id != level.correctId }.id
                InteractionKind.MULTIPLE_CHOICE -> level.choices.first { it.id != level.correctId }.id
            }

            val wrong = PuzzleEvaluator.evaluateSelection(
                level = level,
                selectedId = wrongId,
                previousWrongAttempts = 0,
                alreadyCompleted = false
            )
            assertTrue(wrong is AttemptEvaluation.Incorrect)

            val threeStar = PuzzleEvaluator.evaluateSelection(
                level = level,
                selectedId = level.correctId,
                previousWrongAttempts = 0,
                alreadyCompleted = false
            ) as AttemptEvaluation.Correct
            assertEquals(3, threeStar.stars)
            assertEquals(level.rewardCoins + 15, threeStar.coinsEarned)

            val twoStar = PuzzleEvaluator.evaluateSelection(
                level = level,
                selectedId = level.correctId,
                previousWrongAttempts = 1,
                alreadyCompleted = false
            ) as AttemptEvaluation.Correct
            assertEquals(2, twoStar.stars)

            val oneStar = PuzzleEvaluator.evaluateSelection(
                level = level,
                selectedId = level.correctId,
                previousWrongAttempts = 2,
                alreadyCompleted = false
            ) as AttemptEvaluation.Correct
            assertEquals(1, oneStar.stars)

            val replay = PuzzleEvaluator.evaluateSelection(
                level = level,
                selectedId = level.correctId,
                previousWrongAttempts = 0,
                alreadyCompleted = true
            ) as AttemptEvaluation.Correct
            assertEquals(10, replay.coinsEarned)
        }
    }

    @Test
    fun hotspot_hit_testing_matches_correct_targets_and_foreground_key() {
        // Level 2 overlap region between plant pot and hidden key prioritizes hidden key
        assertEquals("key", PuzzleEvaluator.findHitHotspotId(LevelCatalog.byId(2), 0.82f, 0.66f))
        assertEquals("plant", PuzzleEvaluator.findHitHotspotId(LevelCatalog.byId(2), 0.75f, 0.45f))

        // Every SCENE_HOTSPOTS level resolves its own correctId when tapped at its center
        LevelCatalog.levels
            .filter { it.interactionKind == InteractionKind.SCENE_HOTSPOTS }
            .forEach { level ->
                val target = level.hotspots.first { it.id == level.correctId }
                val cx = (target.left + target.right) / 2f
                val cy = (target.top + target.bottom) / 2f
                assertEquals(level.correctId, PuzzleEvaluator.findHitHotspotId(level, cx, cy))
            }
    }

    @Test
    fun persian_first_defaults_and_localization_formatting() {
        assertEquals(AppLanguage.FA, GameSettings().language)
        assertEquals(AppLanguage.FA, PlayerProgress().settings.language)
        assertEquals(StringsFa, stringsFor(AppLanguage.FA))
        assertEquals(StringsEn, stringsFor(AppLanguage.EN))

        assertEquals("پیچ ذهن", StringsFa.appTitle)
        assertEquals("شروع بازی", StringsFa.startGame)
        assertEquals("محمد قاسمی", StringsFa.developerName)
        assertEquals("Mohammad Ghasemi", StringsEn.developerName)

        assertEquals("۶۰", formatNumber(60, AppLanguage.FA))
        assertEquals("۱۰", formatNumber(10, AppLanguage.FA))
        assertEquals("60", formatNumber(60, AppLanguage.EN))
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun controller_progression_hints_daily_and_language_switch() = runTest(UnconfinedTestDispatcher()) {
        val store = FakeProgressStore()
        val controller = MindTwistController(
            store = store,
            audio = NoOpAudioPlayer(),
            scope = backgroundScope,
            dayKeyProvider = { "2026-12-07" }
        )

        assertEquals(AppLanguage.FA, controller.progress.value.settings.language)
        assertEquals(60, controller.progress.value.coins)

        // Start level 1, tap wrong item, then solve
        controller.startLevel(1)
        controller.onHotspotTapped("bread")
        assertEquals(1, controller.gameplay.value.wrongAttempts)
        assertTrue(controller.gameplay.value.showWrongBanner)

        controller.onHotspotTapped("hammer")
        val completion = controller.gameplay.value.completionResult
        assertNotNull(completion)
        assertEquals(2, completion!!.starsEarned)
        assertFalse(controller.gameplay.value.showWrongBanner)
        assertTrue(controller.progress.value.levels[1]?.completed == true)
        assertTrue(controller.progress.value.levels[2]?.unlocked == true)

        // Unlock hint on Level 2
        val coinsBeforeHint = controller.progress.value.coins
        controller.startLevel(2)
        controller.unlockCurrentHint()
        assertTrue(controller.progress.value.levels[2]?.hintUnlocked == true)
        assertEquals(coinsBeforeHint - 20, controller.progress.value.coins)

        // Solve Daily Challenge
        controller.startDailyChallenge()
        controller.onChoiceSelected("glass_2")
        assertEquals("2026-12-07", controller.progress.value.dailyCompletedDay)
        assertEquals(1, controller.progress.value.dailyStreak)

        // Language toggle FA <-> EN
        controller.toggleLanguage()
        assertEquals(AppLanguage.EN, controller.progress.value.settings.language)
        controller.toggleLanguage()
        assertEquals(AppLanguage.FA, controller.progress.value.settings.language)
    }
}
