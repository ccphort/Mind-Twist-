package com.example.game.logic

import com.example.core.model.PuzzleLevel

sealed interface AttemptEvaluation {
    data class Correct(
        val stars: Int,
        val coinsEarned: Int
    ) : AttemptEvaluation

    data class Incorrect(
        val tappedId: String
    ) : AttemptEvaluation
}

object PuzzleEvaluator {

    fun calculateStars(attemptsUsedIncludingSolve: Int): Int = when {
        attemptsUsedIncludingSolve <= 1 -> 3
        attemptsUsedIncludingSolve == 2 -> 2
        else -> 1
    }

    fun evaluateSelection(
        level: PuzzleLevel,
        selectedId: String,
        previousWrongAttempts: Int,
        alreadyCompleted: Boolean
    ): AttemptEvaluation {
        if (selectedId == level.correctId) {
            val totalAttempts = previousWrongAttempts + 1
            val stars = calculateStars(totalAttempts)
            val coins = if (alreadyCompleted) {
                10
            } else {
                level.rewardCoins + (stars * 5)
            }
            return AttemptEvaluation.Correct(stars = stars, coinsEarned = coins)
        }
        return AttemptEvaluation.Incorrect(tappedId = selectedId)
    }

    fun findHitHotspotId(level: PuzzleLevel, nx: Float, ny: Float): String? {
        // Check smallest / top-most matching hotspot first (reverse order prioritizes foreground items like hidden key)
        return level.hotspots.lastOrNull { it.contains(nx, ny) }?.id
    }
}
