package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.core.model.AppLanguage
import com.example.core.model.GameSettings
import com.example.core.model.LevelProgress
import com.example.core.model.PlayerProgress
import com.example.game.logic.LevelCatalog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.mindTwistDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "mind_twist_2d_progress"
)

interface ProgressStore {
    val progressFlow: Flow<PlayerProgress>
    suspend fun setLanguage(language: AppLanguage)
    suspend fun setSoundEnabled(enabled: Boolean)
    suspend fun setHapticsEnabled(enabled: Boolean)
    suspend fun recordLevelCompletion(
        levelId: Int,
        stars: Int,
        attempts: Int,
        coinsEarned: Int,
        dailyDayKey: String? = null
    )
    suspend fun unlockHint(levelId: Int, cost: Int): Boolean
    suspend fun resetProgress()
}

class ProgressRepository(private val context: Context) : ProgressStore {

    private object Keys {
        val COINS = intPreferencesKey("coins")
        val LANGUAGE = stringPreferencesKey("language")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val HIGHEST_UNLOCKED = intPreferencesKey("highest_unlocked")
        val DAILY_DAY = stringPreferencesKey("daily_completed_day")
        val DAILY_STREAK = intPreferencesKey("daily_streak")

        fun completed(id: Int) = booleanPreferencesKey("lvl_${id}_completed")
        fun stars(id: Int) = intPreferencesKey("lvl_${id}_stars")
        fun bestAttempts(id: Int) = intPreferencesKey("lvl_${id}_best_attempts")
        fun hintUnlocked(id: Int) = booleanPreferencesKey("lvl_${id}_hint")
    }

    override val progressFlow: Flow<PlayerProgress> = context.mindTwistDataStore.data.map { prefs ->
        // Default on first launch MUST be Persian (fa)
        val language = AppLanguage.entries.firstOrNull {
            it.code == prefs[Keys.LANGUAGE]
        } ?: AppLanguage.FA

        val highestUnlocked = (prefs[Keys.HIGHEST_UNLOCKED] ?: 1).coerceAtLeast(1)

        val levelsMap = LevelCatalog.levels.associate { meta ->
            val best = prefs[Keys.bestAttempts(meta.id)]
            val completed = prefs[Keys.completed(meta.id)] ?: false
            meta.id to LevelProgress(
                levelId = meta.id,
                unlocked = meta.id <= highestUnlocked || completed,
                completed = completed,
                stars = prefs[Keys.stars(meta.id)] ?: 0,
                bestAttempts = if (best != null && best > 0) best else null,
                hintUnlocked = prefs[Keys.hintUnlocked(meta.id)] ?: false
            )
        } + (LevelCatalog.DAILY_LEVEL_ID to LevelProgress(
            levelId = LevelCatalog.DAILY_LEVEL_ID,
            unlocked = true,
            completed = false,
            stars = 0,
            hintUnlocked = prefs[Keys.hintUnlocked(LevelCatalog.DAILY_LEVEL_ID)] ?: false
        ))

        PlayerProgress(
            coins = prefs[Keys.COINS] ?: 60,
            levels = levelsMap,
            dailyCompletedDay = prefs[Keys.DAILY_DAY],
            dailyStreak = prefs[Keys.DAILY_STREAK] ?: 0,
            settings = GameSettings(
                language = language,
                soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
                hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true
            )
        )
    }

    override suspend fun setLanguage(language: AppLanguage) {
        context.mindTwistDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    override suspend fun setSoundEnabled(enabled: Boolean) {
        context.mindTwistDataStore.edit { prefs ->
            prefs[Keys.SOUND_ENABLED] = enabled
        }
    }

    override suspend fun setHapticsEnabled(enabled: Boolean) {
        context.mindTwistDataStore.edit { prefs ->
            prefs[Keys.HAPTICS_ENABLED] = enabled
        }
    }

    override suspend fun recordLevelCompletion(
        levelId: Int,
        stars: Int,
        attempts: Int,
        coinsEarned: Int,
        dailyDayKey: String?
    ) {
        context.mindTwistDataStore.edit { prefs ->
            val currentCoins = prefs[Keys.COINS] ?: 60
            prefs[Keys.COINS] = currentCoins + coinsEarned

            if (levelId == LevelCatalog.DAILY_LEVEL_ID && dailyDayKey != null) {
                val prevDay = prefs[Keys.DAILY_DAY]
                if (prevDay != dailyDayKey) {
                    prefs[Keys.DAILY_DAY] = dailyDayKey
                    prefs[Keys.DAILY_STREAK] = (prefs[Keys.DAILY_STREAK] ?: 0) + 1
                }
                return@edit
            }

            val prevStars = prefs[Keys.stars(levelId)] ?: 0
            val prevBest = prefs[Keys.bestAttempts(levelId)]
            val prevUnlocked = prefs[Keys.HIGHEST_UNLOCKED] ?: 1

            prefs[Keys.completed(levelId)] = true
            prefs[Keys.stars(levelId)] = maxOf(prevStars, stars)
            if (prevBest == null || prevBest <= 0 || attempts < prevBest) {
                prefs[Keys.bestAttempts(levelId)] = attempts
            }
            val nextLevel = (levelId + 1).coerceAtMost(LevelCatalog.levels.size)
            if (nextLevel > prevUnlocked) {
                prefs[Keys.HIGHEST_UNLOCKED] = nextLevel
            }
        }
    }

    override suspend fun unlockHint(levelId: Int, cost: Int): Boolean {
        var unlocked = false
        context.mindTwistDataStore.edit { prefs ->
            val already = prefs[Keys.hintUnlocked(levelId)] ?: false
            if (already) {
                unlocked = true
                return@edit
            }
            val currentCoins = prefs[Keys.COINS] ?: 60
            if (currentCoins >= cost) {
                prefs[Keys.COINS] = currentCoins - cost
                prefs[Keys.hintUnlocked(levelId)] = true
                unlocked = true
            }
        }
        return unlocked
    }

    override suspend fun resetProgress() {
        context.mindTwistDataStore.edit { prefs ->
            val lang = prefs[Keys.LANGUAGE]
            val sound = prefs[Keys.SOUND_ENABLED]
            val haptics = prefs[Keys.HAPTICS_ENABLED]
            prefs.clear()
            if (lang != null) prefs[Keys.LANGUAGE] = lang
            if (sound != null) prefs[Keys.SOUND_ENABLED] = sound
            if (haptics != null) prefs[Keys.HAPTICS_ENABLED] = haptics
            prefs[Keys.COINS] = 60
            prefs[Keys.HIGHEST_UNLOCKED] = 1
        }
    }
}
