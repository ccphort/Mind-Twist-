package com.example.game.logic

import com.example.core.model.InteractionKind
import com.example.core.model.PuzzleChoice
import com.example.core.model.PuzzleHotspot
import com.example.core.model.PuzzleLevel
import com.example.core.model.PuzzleMode

object LevelCatalog {

    const val DAILY_LEVEL_ID = 101

    val levels: List<PuzzleLevel> = listOf(
        // Level 1: Odd One Out - Persian Breakfast Table
        PuzzleLevel(
            id = 1,
            mode = PuzzleMode.ODD_ONE_OUT,
            interactionKind = InteractionKind.SCENE_HOTSPOTS,
            titleFa = "میز صبحانه",
            titleEn = "Breakfast Table",
            questionFa = "روی این میز صبحانه، کدام وسیله به اینجا تعلق ندارد؟ رویش بزنید.",
            questionEn = "One item on this breakfast table doesn't belong here. Tap it!",
            hintFa = "کنار نان سنگک، استکان چای و شیشه عسل یک ابزار نجاری افتاده است.",
            hintEn = "Look beside the flatbread, tea glass, and honey jar for a workshop tool.",
            explanationFa = "چکش یک ابزار نجاری است و روی میز صبحانه جایی ندارد؛ بقیه گزینه‌ها اجزای آشنای صبحانه هستند.",
            explanationEn = "A hammer is a carpentry tool, whereas the flatbread, tea, and honey all belong on a breakfast table.",
            correctId = "hammer",
            hotspots = listOf(
                PuzzleHotspot("bread", 0.08f, 0.34f, 0.48f, 0.64f, "نان سنگک", "Flatbread"),
                PuzzleHotspot("tea", 0.54f, 0.25f, 0.88f, 0.56f, "استکان چای", "Tea Glass"),
                PuzzleHotspot("honey", 0.14f, 0.62f, 0.44f, 0.90f, "شیشه عسل", "Honey Jar"),
                PuzzleHotspot("hammer", 0.52f, 0.58f, 0.92f, 0.90f, "چکش", "Hammer")
            ),
            rewardCoins = 25
        ),

        // Level 2: Hidden Object - Cozy Living Room Key
        PuzzleLevel(
            id = 2,
            mode = PuzzleMode.HIDDEN_OBJECT,
            interactionKind = InteractionKind.SCENE_HOTSPOTS,
            titleFa = "کلید گمشده",
            titleEn = "The Lost Key",
            questionFa = "کلید طلاییِ گم‌شده در این اتاق کجا پنهان شده است؟ پیدایش کنید!",
            questionEn = "Where is the missing golden key hidden in this cozy room? Tap it!",
            hintFa = "پشت لبه گلدان سبز رنگ در گوشه راست اتاق را با دقت نگاه کنید.",
            hintEn = "Check just behind the green plant pot near the right side of the rug.",
            explanationFa = "آفرین! کلید طلایی دقیقاً پشت گلدان سبز و کنار لبه قالیچه پنهان شده بود.",
            explanationEn = "Sharp eyes! The golden key was tucked behind the green plant pot near the rug.",
            correctId = "key",
            hotspots = listOf(
                PuzzleHotspot("clock", 0.12f, 0.10f, 0.36f, 0.34f, "ساعت دیواری", "Wall Clock"),
                PuzzleHotspot("sofa", 0.10f, 0.42f, 0.56f, 0.78f, "مبل راحتی", "Armchair"),
                PuzzleHotspot("lamp", 0.48f, 0.18f, 0.68f, 0.48f, "آباژور", "Floor Lamp"),
                PuzzleHotspot("plant", 0.66f, 0.26f, 0.90f, 0.68f, "گلدان", "Plant Pot"),
                PuzzleHotspot("key", 0.76f, 0.65f, 0.95f, 0.85f, "کلید طلایی", "Golden Key")
            ),
            rewardCoins = 30
        ),

        // Level 3: Find the Mistake - Upside-down Teacup
        PuzzleLevel(
            id = 3,
            mode = PuzzleMode.FIND_MISTAKE,
            interactionKind = InteractionKind.SCENE_HOTSPOTS,
            titleFa = "چای‌ریزی عجیب",
            titleEn = "Teatime Mistake",
            questionFa = "در این تصویر یک اشتباه منطقی واضح هست! روی اشتباه بزنید.",
            questionEn = "There is one obvious mistake in this tea scene. Tap what's wrong!",
            hintFa = "به استکانی که دقیقاً زیر جریان چای قرار دارد نگاه کنید.",
            hintEn = "Look closely at the teacup directly underneath the pouring stream.",
            explanationFa = "استکان وسط برعکس روی نعلبکی گذاشته شده است و چای اصلاً داخل آن نمی‌ریزد!",
            explanationEn = "The middle teacup is placed upside-down on its saucer, so tea can't pour into it!",
            correctId = "upside_down_cup",
            hotspots = listOf(
                PuzzleHotspot("teapot", 0.18f, 0.12f, 0.56f, 0.48f, "قوری چای", "Teapot"),
                PuzzleHotspot("cup_left", 0.08f, 0.60f, 0.34f, 0.88f, "استکان چپ", "Left Cup"),
                PuzzleHotspot("upside_down_cup", 0.38f, 0.56f, 0.68f, 0.88f, "استکان وسط", "Middle Cup"),
                PuzzleHotspot("cup_right", 0.70f, 0.60f, 0.94f, 0.88f, "استکان راست", "Right Cup")
            ),
            rewardCoins = 30
        ),

        // Level 4: Counting Puzzle - 2x2 Wooden Window Squares
        PuzzleLevel(
            id = 4,
            mode = PuzzleMode.COUNTING,
            interactionKind = InteractionKind.MULTIPLE_CHOICE,
            titleFa = "پنجره مربعی",
            titleEn = "Window Squares",
            questionFa = "در این قاب پنجره، در مجموع چند مربع وجود دارد؟",
            questionEn = "How many squares in total can you count in this window frame?",
            hintFa = "مربع‌های کوچک داخل پنجره را بشمارید و قاب بزرگ بیرونی را هم فراموش نکنید!",
            hintEn = "Count the small panes, then don't forget the large outer square frame!",
            explanationFa = "۴ مربع کوچک در داخل قاب وجود دارد و خود قاب بیرونی هم ۱ مربع بزرگ می‌سازد؛ پس در مجموع ۵ مربع داریم.",
            explanationEn = "There are 4 small window panes plus 1 big outer frame square, making 5 squares in total!",
            correctId = "5",
            choices = listOf(
                PuzzleChoice("4", "۴ مربع", "4"),
                PuzzleChoice("5", "۵ مربع", "5"),
                PuzzleChoice("6", "۶ مربع", "6"),
                PuzzleChoice("8", "۸ مربع", "8")
            ),
            rewardCoins = 30
        ),

        // Level 5: Pattern Difference - Four Turquoise Tiles
        PuzzleLevel(
            id = 5,
            mode = PuzzleMode.PATTERN_DIFF,
            interactionKind = InteractionKind.SCENE_HOTSPOTS,
            titleFa = "کاشی فیروزه‌ای",
            titleEn = "Turquoise Tiles",
            questionFa = "سه کاشی کاملاً یکسان هستند؛ کدام کاشی طرح متفاوتی دارد؟",
            questionEn = "Three tiles are identical. Tap the one tile with a different pattern!",
            hintFa = "به شکل مرکزی هر چهار کاشی نگاه کنید؛ یکی از آن‌ها به‌جای لوزی، دایره دارد.",
            hintEn = "Check the center shape of each tile—one has a circle instead of a diamond.",
            explanationFa = "سه کاشی مرکز لوزی‌شکل و چهار گلبرگ دارند، اما کاشی پایین-چپ در مرکز خود یک دایره دارد.",
            explanationEn = "Three tiles feature a golden diamond center, while the bottom-left tile has a circle center.",
            correctId = "tile_3",
            hotspots = listOf(
                PuzzleHotspot("tile_1", 0.08f, 0.08f, 0.48f, 0.48f, "کاشی ۱", "Tile 1"),
                PuzzleHotspot("tile_2", 0.52f, 0.08f, 0.92f, 0.48f, "کاشی ۲", "Tile 2"),
                PuzzleHotspot("tile_3", 0.08f, 0.52f, 0.48f, 0.92f, "کاشی ۳", "Tile 3"),
                PuzzleHotspot("tile_4", 0.52f, 0.52f, 0.92f, 0.92f, "کاشی ۴", "Tile 4")
            ),
            rewardCoins = 35
        ),

        // Level 6: Trick Question - 5 Lit Candles
        PuzzleLevel(
            id = 6,
            mode = PuzzleMode.TRICK_QUESTION,
            interactionKind = InteractionKind.MULTIPLE_CHOICE,
            titleFa = "شمع‌های سینی",
            titleEn = "Five Candles",
            questionFa = "۵ شمع روشن بود و ۲ تا را خاموش کردیم. چند شمع روی سینی باقی مانده است؟",
            questionEn = "5 candles were lit and 2 were blown out. How many candles remain on the tray?",
            hintFa = "فقط شعله شمع خاموش می‌شود، خود شمع که از بین نمی‌رود!",
            hintEn = "Blowing out a candle removes the flame, not the candle itself!",
            explanationFa = "شمع‌های خاموش‌شده ناپدید نمی‌شوند؛ فقط شعله آن‌ها خاموش شده است. پس هنوز هر ۵ شمع روی سینی هستند!",
            explanationEn = "The 2 blown-out candles are still sitting right there on the tray—only their flames went out!",
            correctId = "5",
            choices = listOf(
                PuzzleChoice("2", "۲ شمع", "2"),
                PuzzleChoice("3", "۳ شمع", "3"),
                PuzzleChoice("5", "۵ شمع", "5"),
                PuzzleChoice("0", "هیچ‌کدام", "0")
            ),
            rewardCoins = 35
        ),

        // Level 7: Impossible Object - Penrose Triangle on Shelf
        PuzzleLevel(
            id = 7,
            mode = PuzzleMode.IMPOSSIBLE_OBJECT,
            interactionKind = InteractionKind.SCENE_HOTSPOTS,
            titleFa = "شکل غیرممکن",
            titleEn = "Impossible Shape",
            questionFa = "کدام‌یک از این ۴ جسم در دنیای واقعی نمی‌تواند ساخته شود؟",
            questionEn = "Which one of these four objects cannot exist in the real 3D world?",
            hintFa = "چشم‌تان را روی اضلاع مثلث رنگارنگ بچرخانید؛ زوایای آن با هم جور درنمی‌آیند!",
            hintEn = "Follow the beams of the colorful triangle—its corners twist impossibly!",
            explanationFa = "«مثلث پنروز» یک خطای دید هندسی است؛ هر گوشه‌اش منطقی به نظر می‌رسد اما کل شکل در واقعیت غیرممکن است.",
            explanationEn = "The Penrose triangle is a famous optical illusion whose beams twist in ways impossible in real space.",
            correctId = "impossible_triangle",
            hotspots = listOf(
                PuzzleHotspot("mug", 0.08f, 0.10f, 0.46f, 0.46f, "لیوان", "Mug"),
                PuzzleHotspot("pencil", 0.54f, 0.10f, 0.92f, 0.46f, "مداد", "Pencil"),
                PuzzleHotspot("impossible_triangle", 0.08f, 0.52f, 0.48f, 0.92f, "مثلث غیرممکن", "Penrose Triangle"),
                PuzzleHotspot("airplane", 0.54f, 0.52f, 0.92f, 0.92f, "موشک کاغذی", "Paper Plane")
            ),
            rewardCoins = 35
        ),

        // Level 8: Missing Item - Carpet Corner Piece
        PuzzleLevel(
            id = 8,
            mode = PuzzleMode.MISSING_PIECE,
            interactionKind = InteractionKind.MULTIPLE_CHOICE,
            titleFa = "تکه گمشده فرش",
            titleEn = "Missing Rug Piece",
            questionFa = "کدام قطعه جای خالیِ گوشه این قالیچه را به‌درستی کامل می‌کند؟",
            questionEn = "Which piece completes the missing corner of the patterned rug?",
            hintFa = "حاشیه باید خط فیروزه‌ای و یک ستاره کوچک طلایی در گوشه بیرونی داشته باشد.",
            hintEn = "Look for the turquoise border curve paired with a small golden corner star.",
            explanationFa = "قطعه شماره ۲ هم رنگ حاشیه فیروزه‌ای را ادامه می‌دهد و هم ستاره طلایی گوشه قالیچه را درست در جای خود می‌گذارد.",
            explanationEn = "Piece 2 aligns both the turquoise inner border and the golden corner star perfectly.",
            correctId = "piece_2",
            choices = listOf(
                PuzzleChoice("piece_1", "قطعه ۱", "Piece 1"),
                PuzzleChoice("piece_2", "قطعه ۲", "Piece 2"),
                PuzzleChoice("piece_3", "قطعه ۳", "Piece 3"),
                PuzzleChoice("piece_4", "قطعه ۴", "Piece 4")
            ),
            rewardCoins = 40
        ),

        // Level 9: Visual Logic - Fruit Equations
        PuzzleLevel(
            id = 9,
            mode = PuzzleMode.VISUAL_LOGIC,
            interactionKind = InteractionKind.MULTIPLE_CHOICE,
            titleFa = "معادله میوه‌ها",
            titleEn = "Fruit Math",
            questionFa = "با توجه به تصویر، عددِ مناسب به جای علامت سؤال برای «انار» کدام است؟",
            questionEn = "Using the picture equations above, what number does the pomegranate equal?",
            hintFa = "ابتدا از سطر اول مقدار هر سیب را پیدا کنید (نصف ۱۰)، سپس پرتقال و انار را حساب کنید.",
            hintEn = "First find the apple from row 1 (half of 10), then solve the orange and pomegranate.",
            explanationFa = "سیب = ۵ (چون ۵+۵=۱۰)، پرتقال = ۳ (چون ۵+۳=۸) و در نتیجه انار = ۴ است (۳+۴=۷).",
            explanationEn = "Apple = 5 (5+5=10), Orange = 3 (5+3=8), so Pomegranate = 4 (3+4=7)!",
            correctId = "4",
            choices = listOf(
                PuzzleChoice("3", "۳", "3"),
                PuzzleChoice("4", "۴", "4"),
                PuzzleChoice("5", "۵", "5"),
                PuzzleChoice("6", "۶", "6")
            ),
            rewardCoins = 40
        ),

        // Level 10: Mixed Finale - Fox's Treasure Doors
        PuzzleLevel(
            id = 10,
            mode = PuzzleMode.MIXED_CHALLENGE,
            interactionKind = InteractionKind.SCENE_HOTSPOTS,
            titleFa = "گنج روباه باهوش",
            titleEn = "Fox's Treasure",
            questionFa = "به شکل کلیدِ پنهان زیر بوته و نوشته روی تابلو دقت کنید؛ کدام درِ گنج باز می‌شود؟",
            questionEn = "Check the hidden key under the bush and the wooden sign. Which treasure door opens?",
            hintFa = "کلید سرِ ستاره‌ای دارد (در ۳ یا ۴)، و تابلو می‌گوید عدد روی در باید فرد باشد!",
            hintEn = "The hidden key has a star head (Door 9 or 4), and the sign says the number must be odd!",
            explanationFa = "کلیدِ پنهان در چمن ستاره‌ای است (پس فقط درهای ستاره‌دار ۳ و ۴ می‌مانند) و نوشته تابلو عدد فرد را می‌خواهد؛ پس درِ فیروزه‌ای شماره ۹ درست است!",
            explanationEn = "The hidden key has a star head (narrowing to the two star doors) and the sign demands an odd number, leaving Door 9!",
            correctId = "door_3",
            hotspots = listOf(
                PuzzleHotspot("door_1", 0.05f, 0.34f, 0.26f, 0.78f, "در ۷ (مثلث)", "Door 7"),
                PuzzleHotspot("door_2", 0.28f, 0.34f, 0.49f, 0.78f, "در ۴ (دایره)", "Door 4"),
                PuzzleHotspot("door_3", 0.51f, 0.34f, 0.72f, 0.78f, "در ۹ (ستاره)", "Door 9"),
                PuzzleHotspot("door_4", 0.74f, 0.34f, 0.95f, 0.78f, "در ۶ (ستاره)", "Door 6")
            ),
            rewardCoins = 60
        )
    )

    // Real playable Daily Challenge: Water Pipes Trick
    val dailyLevel: PuzzleLevel = PuzzleLevel(
        id = DAILY_LEVEL_ID,
        mode = PuzzleMode.TRICK_QUESTION,
        interactionKind = InteractionKind.MULTIPLE_CHOICE,
        titleFa = "لوله‌های آب",
        titleEn = "Water Pipes",
        questionFa = "اگر شیر آب را باز کنیم، کدام لیوان از همه زودتر پر می‌شود؟",
        questionEn = "When the tap opens, which glass fills up first?",
        hintFa = "مسیر لوله‌ها را دنبال کنید؛ بعضی لوله‌ها در میانه راه بسته شده‌اند!",
        hintEn = "Trace each pipe carefully—some branches are sealed shut!",
        explanationFa = "لوله‌های لیوان ۱، ۳ و ۴ در میانه مسیر مسدود هستند؛ بنابراین آب فقط از مسیر باز به لیوان ۲ می‌رسد و آن را پر می‌کند!",
        explanationEn = "Pipes leading to glasses 1, 3, and 4 are sealed, so water only flows into Glass 2!",
        correctId = "glass_2",
        choices = listOf(
            PuzzleChoice("glass_1", "لیوان ۱", "Glass 1"),
            PuzzleChoice("glass_2", "لیوان ۲", "Glass 2"),
            PuzzleChoice("glass_3", "لیوان ۳", "Glass 3"),
            PuzzleChoice("glass_4", "لیوان ۴", "Glass 4")
        ),
        hintCost = 20,
        rewardCoins = 50
    )

    fun byId(id: Int): PuzzleLevel {
        if (id == DAILY_LEVEL_ID) return dailyLevel
        return levels.firstOrNull { it.id == id } ?: levels.first()
    }
}
