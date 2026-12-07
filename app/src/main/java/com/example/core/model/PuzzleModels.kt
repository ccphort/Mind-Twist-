package com.example.core.model

enum class AppLanguage(val code: String, val displayName: String) {
    FA("fa", "فارسی"),
    EN("en", "English")
}

enum class PuzzleMode {
    ODD_ONE_OUT,
    HIDDEN_OBJECT,
    FIND_MISTAKE,
    COUNTING,
    PATTERN_DIFF,
    TRICK_QUESTION,
    IMPOSSIBLE_OBJECT,
    MISSING_PIECE,
    VISUAL_LOGIC,
    MIXED_CHALLENGE
}

enum class InteractionKind {
    SCENE_HOTSPOTS,
    MULTIPLE_CHOICE
}

data class PuzzleChoice(
    val id: String,
    val labelFa: String,
    val labelEn: String
) {
    fun label(language: AppLanguage): String =
        if (language == AppLanguage.FA) labelFa else labelEn
}

data class PuzzleHotspot(
    val id: String,
    /** Normalized bounds [0f..1f] within the illustrated 2D puzzle canvas */
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float,
    val labelFa: String,
    val labelEn: String
) {
    fun label(language: AppLanguage): String =
        if (language == AppLanguage.FA) labelFa else labelEn

    fun contains(nx: Float, ny: Float): Boolean =
        nx in left..right && ny in top..bottom
}

data class PuzzleLevel(
    val id: Int,
    val mode: PuzzleMode,
    val interactionKind: InteractionKind,
    val titleFa: String,
    val titleEn: String,
    val questionFa: String,
    val questionEn: String,
    val hintFa: String,
    val hintEn: String,
    val explanationFa: String,
    val explanationEn: String,
    val correctId: String,
    val hotspots: List<PuzzleHotspot> = emptyList(),
    val choices: List<PuzzleChoice> = emptyList(),
    val hintCost: Int = 20,
    val rewardCoins: Int = 30
) {
    fun title(language: AppLanguage): String = if (language == AppLanguage.FA) titleFa else titleEn
    fun question(language: AppLanguage): String = if (language == AppLanguage.FA) questionFa else questionEn
    fun hint(language: AppLanguage): String = if (language == AppLanguage.FA) hintFa else hintEn
    fun explanation(language: AppLanguage): String = if (language == AppLanguage.FA) explanationFa else explanationEn
}

data class LevelProgress(
    val levelId: Int,
    val unlocked: Boolean = levelId == 1,
    val completed: Boolean = false,
    val stars: Int = 0,
    val bestAttempts: Int? = null,
    val hintUnlocked: Boolean = false
)

data class GameSettings(
    val language: AppLanguage = AppLanguage.FA,
    val soundEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true
)

data class PlayerProgress(
    val coins: Int = 60,
    val levels: Map<Int, LevelProgress> = emptyMap(),
    val dailyCompletedDay: String? = null,
    val dailyStreak: Int = 0,
    val settings: GameSettings = GameSettings()
) {
    val totalStars: Int
        get() = levels.values.sumOf { it.stars }

    val completedCount: Int
        get() = levels.values.count { it.completed }
}

data class CompletionResult(
    val levelId: Int,
    val isDailyChallenge: Boolean,
    val attempts: Int,
    val starsEarned: Int,
    val coinsEarned: Int
)
