package com.example.core.localization

import com.example.core.model.AppLanguage
import com.example.core.model.PuzzleMode

data class AppStrings(
    val appTitle: String,
    val appSubtitle: String,
    val splashTagline: String,
    val tapToStart: String,
    val startGame: String,
    val continueGame: String,
    val selectLevels: String,
    val dailyChallengeTitle: String,
    val dailyChallengeReady: String,
    val dailyChallengeDone: String,
    val dailyRewardBadge: String,
    val settings: String,
    val aboutGame: String,
    val developerTitle: String,
    val developerName: String,
    val aboutDescription: String,
    val offlineBadge: String,
    val coinsLabel: String,
    val starsLabel: String,
    val progressLabel: String,
    val levelSelectTitle: String,
    val levelNumberFormat: String,
    val levelLockedLabel: String,
    val levelLockedToast: String,
    val levelCompletedLabel: String,
    val levelAvailableLabel: String,
    val playButton: String,
    val replayButton: String,
    val hintButton: String,
    val hintTitle: String,
    val unlockHintPrompt: String,
    val unlockHintButton: String,
    val notEnoughCoins: String,
    val close: String,
    val wrongTapFeedback: String,
    val tapHintInstruction: String,
    val solvedTitle: String,
    val explanationTitle: String,
    val nextLevelButton: String,
    val finishChapterButton: String,
    val backToLevels: String,
    val backToMenu: String,
    val languageTitle: String,
    val languageSubtitle: String,
    val soundTitle: String,
    val soundSubtitle: String,
    val hapticsTitle: String,
    val hapticsSubtitle: String,
    val resetProgressTitle: String,
    val resetProgressSubtitle: String,
    val resetConfirmTitle: String,
    val resetConfirmBody: String,
    val confirm: String,
    val cancel: String,
    val progressResetToast: String,
    val backLabel: String,
    val dailyTitleBar: String
) {
    fun modeLabel(mode: PuzzleMode): String = if (this === StringsFa) {
        when (mode) {
            PuzzleMode.ODD_ONE_OUT -> "مورد متفاوت"
            PuzzleMode.HIDDEN_OBJECT -> "شیء پنهان"
            PuzzleMode.FIND_MISTAKE -> "پیدا کردن اشتباه"
            PuzzleMode.COUNTING -> "شمارش"
            PuzzleMode.PATTERN_DIFF -> "تفاوت الگو"
            PuzzleMode.TRICK_QUESTION -> "معمای فریبنده"
            PuzzleMode.IMPOSSIBLE_OBJECT -> "شیء غیرممکن"
            PuzzleMode.MISSING_PIECE -> "قطعه گمشده"
            PuzzleMode.VISUAL_LOGIC -> "منطق تصویری"
            PuzzleMode.MIXED_CHALLENGE -> "چالش ترکیبی"
        }
    } else {
        when (mode) {
            PuzzleMode.ODD_ONE_OUT -> "Odd One Out"
            PuzzleMode.HIDDEN_OBJECT -> "Hidden Object"
            PuzzleMode.FIND_MISTAKE -> "Find Mistake"
            PuzzleMode.COUNTING -> "Counting"
            PuzzleMode.PATTERN_DIFF -> "Pattern Match"
            PuzzleMode.TRICK_QUESTION -> "Trick Riddle"
            PuzzleMode.IMPOSSIBLE_OBJECT -> "Impossible Shape"
            PuzzleMode.MISSING_PIECE -> "Missing Piece"
            PuzzleMode.VISUAL_LOGIC -> "Visual Logic"
            PuzzleMode.MIXED_CHALLENGE -> "Mixed Finale"
        }
    }
}

val StringsFa = AppStrings(
    appTitle = "پیچ ذهن",
    appSubtitle = "معماهای دیداری، نکته‌های پنهان و چالش‌های بامزه",
    splashTagline = "با یک نگاه دقیق‌تر دنیا را ببین!",
    tapToStart = "برای ورود لمس کنید",
    startGame = "شروع بازی",
    continueGame = "ادامه بازی",
    selectLevels = "مراحل بازی",
    dailyChallengeTitle = "چالش روزانه",
    dailyChallengeReady = "معمای ویژه امروز آماده است • ۵۰ سکه جایزه",
    dailyChallengeDone = "چالش امروز کامل شد! فردا دوباره سر بزنید",
    dailyRewardBadge = "+۵۰ سکه",
    settings = "تنظیمات",
    aboutGame = "درباره بازی",
    developerTitle = "طراح و توسعه‌دهنده",
    developerName = "محمد قاسمی",
    aboutDescription = "«پیچ ذهن» مجموعه‌ای از معماهای تصویری، دقت و منطق روزمره است که بدون نیاز به اینترنت و با طراحی دوستانه برای همه سنین ساخته شده است.",
    offlineBadge = "اجرای کاملاً آفلاین • بدون نیاز به ثبت‌نام",
    coinsLabel = "سکه",
    starsLabel = "ستاره",
    progressLabel = "پیشرفت شما",
    levelSelectTitle = "انتخاب مرحله",
    levelNumberFormat = "مرحله %s",
    levelLockedLabel = "قفل است",
    levelLockedToast = "ابتدا مرحله قبل را حل کنید تا این مرحله باز شود!",
    levelCompletedLabel = "حل‌شده",
    levelAvailableLabel = "آماده بازی",
    playButton = "بازی",
    replayButton = "تکرار",
    hintButton = "راهنما",
    hintTitle = "راهنمای معما",
    unlockHintPrompt = "می‌خواهید راهنمای این معما را با سکه باز کنید؟",
    unlockHintButton = "باز کردن راهنما",
    notEnoughCoins = "سکه کافی ندارید! با حل مراحل بیشتر سکه بگیرید.",
    close = "بستن",
    wrongTapFeedback = "این نبود! یک بار دیگر با دقت به تصویر نگاه کنید.",
    tapHintInstruction = "روی بخش درست در تصویر یا گزینه صحیح بزنید",
    solvedTitle = "آفرین! درست حدس زدید",
    explanationTitle = "توضیح معما",
    nextLevelButton = "مرحله بعدی",
    finishChapterButton = "بازگشت به مراحل",
    backToLevels = "فهرست مراحل",
    backToMenu = "منوی اصلی",
    languageTitle = "زبان بازی",
    languageSubtitle = "انتخاب بین فارسی (پیش‌فرض) و انگلیسی",
    soundTitle = "افکت‌های صوتی",
    soundSubtitle = "پخش صدای ملایم هنگام انتخاب و حل معما",
    hapticsTitle = "لرزش لمسی",
    hapticsSubtitle = "بازخورد ظریف هنگام لمس گزینه‌ها",
    resetProgressTitle = "پاک‌کردن پیشرفت بازی",
    resetProgressSubtitle = "بازنشانی مراحل، ستاره‌ها و سکه‌های ذخیره‌شده",
    resetConfirmTitle = "پیشرفت بازی پاک شود؟",
    resetConfirmBody = "با تأیید این گزینه، همه مراحل قفل شده، ستاره‌ها پاک می‌شوند و سکه‌ها به ۶۰ سکه اولیه برمی‌گردند.",
    confirm = "بله، پاک کن",
    cancel = "انصراف",
    progressResetToast = "پیشرفت بازی با موفقیت بازنشانی شد",
    backLabel = "بازگشت",
    dailyTitleBar = "چالش روزانه"
)

val StringsEn = AppStrings(
    appTitle = "Mind Twist",
    appSubtitle = "Friendly 2D visual puzzles & clever brain teasers",
    splashTagline = "Look closer, smile smarter!",
    tapToStart = "Tap anywhere to begin",
    startGame = "Start Game",
    continueGame = "Continue",
    selectLevels = "Levels",
    dailyChallengeTitle = "Daily Challenge",
    dailyChallengeReady = "Today's bonus riddle is ready • +50 Coins",
    dailyChallengeDone = "Completed today! Come back tomorrow",
    dailyRewardBadge = "+50 Coins",
    settings = "Settings",
    aboutGame = "About",
    developerTitle = "Developer",
    developerName = "Mohammad Ghasemi",
    aboutDescription = "Mind Twist is a warm, offline-first 2D visual brain-teaser collection designed for everyday players of all ages.",
    offlineBadge = "100% Offline • No account needed",
    coinsLabel = "Coins",
    starsLabel = "Stars",
    progressLabel = "Your Progress",
    levelSelectTitle = "Select Level",
    levelNumberFormat = "Level %s",
    levelLockedLabel = "Locked",
    levelLockedToast = "Solve the previous level first to unlock this one!",
    levelCompletedLabel = "Solved",
    levelAvailableLabel = "Playable",
    playButton = "Play",
    replayButton = "Replay",
    hintButton = "Hint",
    hintTitle = "Puzzle Hint",
    unlockHintPrompt = "Unlock this puzzle's hint using coins?",
    unlockHintButton = "Unlock Hint",
    notEnoughCoins = "Not enough coins! Solve levels to earn more.",
    close = "Close",
    wrongTapFeedback = "Not quite! Look closely at the picture and try again.",
    tapHintInstruction = "Tap the right spot in the picture or pick an answer",
    solvedTitle = "Well Done!",
    explanationTitle = "Why it works",
    nextLevelButton = "Next Level",
    finishChapterButton = "All Levels",
    backToLevels = "All Levels",
    backToMenu = "Main Menu",
    languageTitle = "Language",
    languageSubtitle = "Switch between Persian (RTL) and English (LTR)",
    soundTitle = "Sound Effects",
    soundSubtitle = "Pleasant chimes for taps and solved puzzles",
    hapticsTitle = "Haptic Feedback",
    hapticsSubtitle = "Gentle vibration on interactions",
    resetProgressTitle = "Reset Progress",
    resetProgressSubtitle = "Clear solved levels, stars, and earned coins",
    resetConfirmTitle = "Reset All Progress?",
    resetConfirmBody = "This resets unlocked levels, clears stars, and restores your starting 60 coins.",
    confirm = "Reset",
    cancel = "Cancel",
    progressResetToast = "Progress has been reset",
    backLabel = "Back",
    dailyTitleBar = "Daily Challenge"
)

fun stringsFor(language: AppLanguage): AppStrings = when (language) {
    AppLanguage.FA -> StringsFa
    AppLanguage.EN -> StringsEn
}

fun formatNumber(value: Int, language: AppLanguage): String {
    if (language == AppLanguage.EN) return value.toString()
    val persianDigits = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
    return value.toString().map { ch ->
        if (ch in '0'..'9') persianDigits[ch - '0'] else ch
    }.joinToString("")
}
