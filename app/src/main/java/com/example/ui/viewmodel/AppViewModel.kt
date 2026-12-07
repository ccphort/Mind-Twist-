package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.audio.GameAudioPlayer
import com.example.core.audio.SoundEffectManager
import com.example.core.model.AppLanguage
import com.example.core.model.CompletionResult
import com.example.core.model.PlayerProgress
import com.example.core.model.PuzzleLevel
import com.example.data.ProgressRepository
import com.example.data.ProgressStore
import com.example.game.logic.AttemptEvaluation
import com.example.game.logic.LevelCatalog
import com.example.game.logic.PuzzleEvaluator
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class GameplayUiState(
    val level: PuzzleLevel = LevelCatalog.levels.first(),
    val wrongAttempts: Int = 0,
    val wrongShakeNonce: Int = 0,
    val lastWrongHotspotId: String? = null,
    val showWrongBanner: Boolean = false,
    val completionResult: CompletionResult? = null,
    val showHintDialog: Boolean = false,
    val notEnoughCoinsWarning: Boolean = false
) {
    val currentLevelId: Int
        get() = level.id

    val isDailyChallenge: Boolean
        get() = level.id == LevelCatalog.DAILY_LEVEL_ID

    val isSolved: Boolean
        get() = completionResult != null
}

class MindTwistController(
    private val store: ProgressStore,
    private val audio: GameAudioPlayer,
    private val scope: CoroutineScope,
    private val dayKeyProvider: () -> String = {
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }
) {
    private val _progress = MutableStateFlow(PlayerProgress())
    val progress: StateFlow<PlayerProgress> = _progress.asStateFlow()

    private val _gameplay = MutableStateFlow(GameplayUiState())
    val gameplay: StateFlow<GameplayUiState> = _gameplay.asStateFlow()

    private var completionRecordedForRun = false

    init {
        scope.launch {
            store.progressFlow.collect { latest ->
                _progress.value = latest
                audio.isEnabled = latest.settings.soundEnabled
            }
        }
    }

    fun startLevel(levelId: Int) {
        completionRecordedForRun = false
        val level = LevelCatalog.byId(levelId)
        _gameplay.value = GameplayUiState(level = level)
    }

    fun startDailyChallenge() {
        startLevel(LevelCatalog.DAILY_LEVEL_ID)
    }

    fun restartCurrentLevel() {
        startLevel(_gameplay.value.currentLevelId)
        audio.playTap()
    }

    fun onHotspotTapped(hotspotId: String) {
        evaluateAnswer(selectedId = hotspotId, isHotspot = true)
    }

    fun onChoiceSelected(choiceId: String) {
        evaluateAnswer(selectedId = choiceId, isHotspot = false)
    }

    private fun evaluateAnswer(selectedId: String, isHotspot: Boolean) {
        val current = _gameplay.value
        if (current.isSolved) return

        val level = current.level
        val isDaily = level.id == LevelCatalog.DAILY_LEVEL_ID
        val alreadyCompleted = if (isDaily) {
            _progress.value.dailyCompletedDay == dayKeyProvider()
        } else {
            _progress.value.levels[level.id]?.completed == true
        }

        when (
            val evaluation = PuzzleEvaluator.evaluateSelection(
                level = level,
                selectedId = selectedId,
                previousWrongAttempts = current.wrongAttempts,
                alreadyCompleted = alreadyCompleted
            )
        ) {
            is AttemptEvaluation.Correct -> {
                if (completionRecordedForRun) return
                completionRecordedForRun = true
                audio.playVictory()

                val totalAttempts = current.wrongAttempts + 1
                val result = CompletionResult(
                    levelId = level.id,
                    isDailyChallenge = isDaily,
                    attempts = totalAttempts,
                    starsEarned = evaluation.stars,
                    coinsEarned = evaluation.coinsEarned
                )
                _gameplay.update {
                    it.copy(
                        showWrongBanner = false,
                        lastWrongHotspotId = null,
                        completionResult = result
                    )
                }

                val dayKey = if (isDaily) dayKeyProvider() else null
                scope.launch {
                    store.recordLevelCompletion(
                        levelId = level.id,
                        stars = evaluation.stars,
                        attempts = totalAttempts,
                        coinsEarned = evaluation.coinsEarned,
                        dailyDayKey = dayKey
                    )
                }
            }

            is AttemptEvaluation.Incorrect -> {
                audio.playGentleWrong()
                _gameplay.update {
                    it.copy(
                        wrongAttempts = it.wrongAttempts + 1,
                        wrongShakeNonce = it.wrongShakeNonce + 1,
                        lastWrongHotspotId = if (isHotspot) evaluation.tappedId else null,
                        showWrongBanner = true
                    )
                }
            }
        }
    }

    fun openHintDialog() {
        audio.playTap()
        _gameplay.update { it.copy(showHintDialog = true, notEnoughCoinsWarning = false) }
    }

    fun closeHintDialog() {
        _gameplay.update { it.copy(showHintDialog = false, notEnoughCoinsWarning = false) }
    }

    fun unlockCurrentHint() {
        val level = _gameplay.value.level
        scope.launch {
            val ok = store.unlockHint(level.id, level.hintCost)
            if (ok) {
                audio.playUnlock()
                _gameplay.update { it.copy(notEnoughCoinsWarning = false) }
            } else {
                audio.playGentleWrong()
                _gameplay.update { it.copy(notEnoughCoinsWarning = true) }
            }
        }
    }

    fun setLanguage(language: AppLanguage) {
        audio.playTap()
        scope.launch { store.setLanguage(language) }
    }

    fun toggleLanguage() {
        val next = if (_progress.value.settings.language == AppLanguage.FA) {
            AppLanguage.EN
        } else {
            AppLanguage.FA
        }
        setLanguage(next)
    }

    fun setSoundEnabled(enabled: Boolean) {
        scope.launch {
            store.setSoundEnabled(enabled)
            audio.isEnabled = enabled
            if (enabled) audio.playTap()
        }
    }

    fun setHapticsEnabled(enabled: Boolean) {
        audio.playTap()
        scope.launch { store.setHapticsEnabled(enabled) }
    }

    fun resetProgress() {
        audio.playTap()
        scope.launch { store.resetProgress() }
    }

    fun currentDayKey(): String = dayKeyProvider()
}

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val controller = MindTwistController(
        store = ProgressRepository(application.applicationContext),
        audio = SoundEffectManager(),
        scope = viewModelScope
    )

    val progress: StateFlow<PlayerProgress> = controller.progress
    val gameplay: StateFlow<GameplayUiState> = controller.gameplay

    fun startLevel(levelId: Int) = controller.startLevel(levelId)
    fun startDailyChallenge() = controller.startDailyChallenge()
    fun restartCurrentLevel() = controller.restartCurrentLevel()
    fun onHotspotTapped(hotspotId: String) = controller.onHotspotTapped(hotspotId)
    fun onChoiceSelected(choiceId: String) = controller.onChoiceSelected(choiceId)
    fun openHintDialog() = controller.openHintDialog()
    fun closeHintDialog() = controller.closeHintDialog()
    fun unlockCurrentHint() = controller.unlockCurrentHint()
    fun setLanguage(language: AppLanguage) = controller.setLanguage(language)
    fun toggleLanguage() = controller.toggleLanguage()
    fun setSoundEnabled(enabled: Boolean) = controller.setSoundEnabled(enabled)
    fun setHapticsEnabled(enabled: Boolean) = controller.setHapticsEnabled(enabled)
    fun resetProgress() = controller.resetProgress()
    fun currentDayKey(): String = controller.currentDayKey()
}
