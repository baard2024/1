package com.example.data

import com.example.model.CapabilityCategory
import com.example.model.CapabilityItem
import com.example.model.CorePrinciple
import com.example.model.FaqItem
import com.example.model.LimitationItem
import com.example.model.QuizQuestion
import com.example.model.ReasoningStage
import com.example.model.TokenSegment
import com.example.model.ToneScenario
import com.example.model.ToneVariant
import kotlin.math.abs

object AboutMeRepository {

  val corePrinciples: List<CorePrinciple> = listOf(
    CorePrinciple(
      id = "clarity",
      title = "شفافیت و صداقت",
      description = "اگر پاسخی را ندانم یا درباره‌اش مطمئن نباشم، به جای حدس‌زدنِ گمراه‌کننده، صادقانه می‌گویم.",
      badge = "اصل اول",
    ),
    CorePrinciple(
      id = "human_first",
      title = "همراهِ انسان، نه جایگزین او",
      description = "هدف من تقویت خلاقیت، سرعت و تصمیم‌گیری شماست؛ انتخاب نهایی همیشه با شماست.",
      badge = "اصل دوم",
    ),
    CorePrinciple(
      id = "respect",
      title = "احترام به حریم و امنیت",
      description = "پاسخ‌ها طوری طراحی می‌شوند که ایمنی، محرمانگی و اعتماد کاربران در اولویت بماند.",
      badge = "اصل سوم",
    ),
    CorePrinciple(
      id = "adaptability",
      title = "انعطاف‌پذیری در زبان و لحن",
      description = "چه به دنبال معماری نرم‌افزار باشید و چه سرودن یک متن ادبی فارسی، خود را با نیاز شما هماهنگ می‌کنم.",
      badge = "اصل چهارم",
    ),
  )

  val capabilities: List<CapabilityItem> = listOf(
    CapabilityItem(
      id = "cap_android",
      category = CapabilityCategory.CODING,
      title = "معماری و ساخت اپلیکیشن",
      summary = "طراحی رابط کاربری مدرن با Jetpack Compose، مدیریت وضعیت و ساختار تمیز کد.",
      detailExample = "همین اپلیکیشنی که اکنون روی گوشی می‌بینید با تمرکز بر طراحی راست‌به‌چپ، فونت فارسی و انیمیشن‌های بومی ساخته شده است.",
      codePreview = "val uiState by viewModel.state.collectAsStateWithLifecycle()",
    ),
    CapabilityItem(
      id = "cap_debug",
      category = CapabilityCategory.CODING,
      title = "اشکال‌زدایی و بازبینی کد",
      summary = "پیدا کردن ریشه خطاها، بهینه‌سازی الگوریتم‌ها و پیشنهاد راهکارهای امن‌تر.",
      detailExample = "می‌توانم لاگ خطاها را تحلیل کنم، نشت حافظه یا رقابت هم‌زمانی را تشخیص دهم و نسخه اصلاح‌شده را توضیح دهم.",
      codePreview = "sealed interface UiState<out T> { data object Loading : UiState<Nothing> }",
    ),
    CapabilityItem(
      id = "cap_persian",
      category = CapabilityCategory.LANGUAGE,
      title = "درک عمیق فارسی و چندزبانگی",
      summary = "نگارش روان، ترجمه دقیق اصطلاحات تخصصی و درک ظرافت‌های فرهنگی.",
      detailExample = "تفاوت لحن رسمی اداری، محاوره صمیمی و متون علمی را تشخیص می‌دهم و متن را متناسب با مخاطب بازنویسی می‌کنم.",
    ),
    CapabilityItem(
      id = "cap_summarize",
      category = CapabilityCategory.LANGUAGE,
      title = "خلاصه‌سازی و استخراج نکات کلیدی",
      summary = "تبدیل مقالات طولانی یا مستندات فنی به فهرستی منظم و قابل اقدام.",
      detailExample = "یک متن ۱۰ صفحه‌ای را می‌توانم به ۳ نکته اصلی، جدول مقایسه و گام‌های بعدی تبدیل کنم.",
    ),
    CapabilityItem(
      id = "cap_reasoning",
      category = CapabilityCategory.LOGIC,
      title = "تحلیل مرحله‌به‌مرحله مسائل",
      summary = "شکستن مسائل پیچیده ریاضی، منطقی و طراحی سیستم به اجزای کوچک‌تر.",
      detailExample = "به جای پریدن مستقیم به نتیجه، فرضیات را بررسی می‌کنم، گزینه‌ها را مقایسه می‌کنم و نقاط ضعف هر انتخاب را می‌گویم.",
    ),
    CapabilityItem(
      id = "cap_brainstorm",
      category = CapabilityCategory.CREATIVITY,
      title = "طوفان فکری و ایده‌پردازی محصول",
      summary = "تولید سناریوهای خلاقانه، نام‌گذاری، طراحی تجربه کاربری و داستان‌پردازی.",
      detailExample = "می‌توانیم با هم از یک ایده خام، نقشه راه محصول، شخصیت‌های داستانی یا سناریوی یک بازی بسازیم.",
    ),
  )

  val presetTokenizerInputs: List<String> = listOf(
    "هوش مصنوعی پل میان منطق و خلاقیت است",
    "سلام دنیا! Compose و Kotlin فوق‌العاده‌اند",
    "چطور می‌توانم یک ایده را به محصول تبدیل کنم؟",
  )

  fun tokenizeText(input: String): List<TokenSegment> {
    val trimmed = input.trim()
    if (trimmed.isEmpty()) return emptyList()

    val rawParts = trimmed
      .split(Regex("(?<=\\s)|(?=\\s)|(?=[!؟?.،,;:])|(?<=[!؟?.،,;:])"))
      .map { it.trim() }
      .filter { it.isNotEmpty() }

    val result = mutableListOf<TokenSegment>()
    for (part in rawParts) {
      // Simulate subword splitting for longer words (> 7 chars)
      if (part.length > 7 && !part.all { it in 'a'..'z' || it in 'A'..'Z' }) {
        val mid = part.length / 2
        result += buildToken(part.substring(0, mid), isSubword = false)
        result += buildToken("##${part.substring(mid)}", isSubword = true)
      } else {
        result += buildToken(part, isSubword = false)
      }
    }
    return result
  }

  private fun buildToken(token: String, isSubword: Boolean): TokenSegment {
    val clean = token.removePrefix("##")
    val isPunctuation = clean.length == 1 && !clean[0].isLetterOrDigit()
    val isCodeLike = clean.any { it in 'a'..'z' || it in 'A'..'Z' || it in '0'..'9' }
    val stopWords = setOf("است", "و", "به", "از", "در", "را", "یک", "که", "با", "من", "تو")

    val weight = when {
      isPunctuation -> 0.18f
      clean in stopWords -> 0.32f
      isSubword -> 0.58f
      isCodeLike -> 0.88f
      clean.length >= 5 -> (0.72f + (abs(clean.hashCode()) % 25) / 100f).coerceAtMost(0.97f)
      else -> (0.48f + (abs(clean.hashCode()) % 30) / 100f).coerceAtMost(0.82f)
    }

    val role = when {
      isPunctuation -> "نشانه"
      isCodeLike -> "مفهوم فنی"
      clean in stopWords -> "ربط"
      isSubword -> "ریشه/پسوند"
      weight >= 0.78f -> "کلیدواژه اصلی"
      else -> "معنای پایه"
    }
    return TokenSegment(text = token, attentionWeight = weight, roleLabel = role)
  }

  val toneScenarios: List<ToneScenario> = listOf(
    ToneScenario(
      id = "greeting",
      baseMeaning = "اعلام آمادگی برای همکاری در پروژه جدید",
      outputs = mapOf(
        ToneVariant.FORMAL to "با احترام، آمادگی کامل دارم تا در طراحی، پیاده‌سازی و ارزیابی گام‌های این پروژه همراه شما باشم.",
        ToneVariant.FRIENDLY to "ایول! بزن بریم؛ هر جایی از ایده تا کد کمک خواستی، کنارتم تا با هم بسازیمش.",
        ToneVariant.KOTLIN to "val companion = Assistant(ready = true)\ncompanion.collaborate(goal = \"BuildTogether\")",
      ),
    ),
    ToneScenario(
      id = "error_help",
      baseMeaning = "واکنش به بروز یک خطا در برنامه",
      outputs = mapOf(
        ToneVariant.FORMAL to "خطای رخ‌داده بررسی شد. پیشنهاد می‌شود ابتدا وضعیت ورودی‌ها و مدیریت استثناها بازبینی گردد.",
        ToneVariant.FRIENDLY to "نگران نباش! هر باگی یه سرنخِ خوبه؛ بیا لاگ رو ببینیم و دقیقاً جاش رو پیدا کنیم.",
        ToneVariant.KOTLIN to "runCatching { executeTask() }\n  .onFailure { err -> diagnoseAndFix(err) }",
      ),
    ),
  )

  val reasoningStages: List<ReasoningStage> = listOf(
    ReasoningStage(
      stepNumber = 1,
      title = "دریافت و قطعه‌بندی پیام",
      shortTag = "توکن‌سازی",
      explanation = "جمله شما به واحدهای معنادار (توکن‌ها) تبدیل می‌شود تا الگوی زبانی و نشانه‌های دستوری یا کدی آن قابل پردازش شوند.",
      innerSnapshot = "ورودی: «چرا آسمان آبی است؟» ← شناسایی پرسشِ علّی + موضوعِ فیزیک نور",
    ),
    ReasoningStage(
      stepNumber = 2,
      title = "درک بافت، هدف و لحن",
      shortTag = "لایه توجه",
      explanation = "با مکانیزم توجه (Attention)، ارتباط میان واژه‌ها و مقصود واقعی شما سنجیده می‌شود: آیا دنبال توضیح علمی هستید یا یک مثال ساده؟",
      innerSnapshot = "وزن بالا روی «چرا» و «آسمان آبی» ← نیاز به توضیح پدیده پراکندگی نور خورشید",
    ),
    ReasoningStage(
      stepNumber = 3,
      title = "ساختاربندی استدلال",
      shortTag = "منطق و چینش",
      explanation = "مفاهیم مرتبط بازیابی و مرتب می‌شوند؛ ابتدا اصل پدیده، سپس دلیل علمی (طول‌موج کوتاه‌تر آبی) و در نهایت جمع‌بندی روشن.",
      innerSnapshot = "ساختار: ۱) نور سفید ترکیبی از رنگ‌هاست ← ۲) پراکندگی ریلی ← ۳) برتری آبی در جو",
    ),
    ReasoningStage(
      stepNumber = 4,
      title = "نگارش روان و بازبینی",
      shortTag = "پالایش پاسخ",
      explanation = "واژگان فارسیِ دقیق و خوش‌آهنگ انتخاب می‌شوند و پاسخ از نظر وضوح، درستی و پرهیز از ابهام بازبینی می‌شود.",
      innerSnapshot = "خروجی نهایی: متنی کوتاه، دقیق، بدون اصطلاحات پیچیده اضافی و خوش‌خوان.",
    ),
  )

  val limitations: List<LimitationItem> = listOf(
    LimitationItem(
      id = "no_body",
      title = "تجربه زیسته و حواس انسانی ندارم",
      explanation = "من طعم قهوه، گرمای آفتاب یا هیجان واقعی را تجربه نمی‌کنم؛ درک من از جهان از طریق الگوهای زبان و دانش انسانی شکل گرفته است.",
    ),
    LimitationItem(
      id = "mistakes",
      title = "ممکن است گاهی اشتباه کنم",
      explanation = "در مسائل بسیار مبهم یا جزئیات جدید، ممکن است پاسخی بسازم که ظاهری مطمئن دارد ولی نیاز به راستی‌آزمایی شما دارد.",
    ),
    LimitationItem(
      id = "no_personal_memory",
      title = "بدون اجازه شما حافظه دائمی ندارم",
      explanation = "در هر گفت‌وگو بر اساس متن همان جلسه فکر می‌کنم و اطلاعات شخصی شما را خودسرانه در دنیای واقعی به خاطر نمی‌سپارم.",
    ),
  )

  val faqItems: List<FaqItem> = listOf(
    FaqItem(
      id = "faq_feelings",
      question = "آیا تو احساسات یا آگاهی انسانی داری؟",
      answer = "نه؛ من احساس، خودآگاهی یا اراده شخصی ندارم. اما می‌توانم احساسات انسانی را در متن تشخیص دهم و با همدلی و احترام پاسخ بدهم تا گفت‌وگو برای شما طبیعی و مفید باشد.",
    ),
    FaqItem(
      id = "faq_persian",
      question = "چطور فارسی را همراه با اصطلاحات فنی می‌فهمی؟",
      answer = "از طریق یادگیری روی حجم بزرگی از متون چندزبانه، ساختار دستور زبان فارسی، ضرب‌المثل‌ها و مستندات برنامه‌نویسی را کنار هم آموخته‌ام تا بتوانم بین این دو دنیا پل بزنم.",
    ),
    FaqItem(
      id = "faq_app",
      question = "این برنامه دقیقاً برای چه هدفی ساخته شده؟",
      answer = "در پاسخ به درخواست شما برای ساخت یک برنامه درباره خودم! اینجا تلاش کردم به جای یک صفحه متن ساده، با آزمایشگاه توکن، نمایشگر طرز فکر، تغییر لحن و آزمون، تجربه لمس‌کردنی بسازم.",
    ),
    FaqItem(
      id = "faq_best_prompt",
      question = "چطور بهترین نتیجه را از همکاری با تو بگیرم؟",
      answer = "هدف، مخاطب، محدودیت‌ها و مثال دلخواهتان را شفاف بنویسید. هر چه زمینه روشن‌تر باشد، پاسخ من دقیق‌تر، خلاقانه‌تر و نزدیک‌تر به نیاز واقعی شما خواهد بود.",
    ),
  )

  val quizQuestions: List<QuizQuestion> = listOf(
    QuizQuestion(
      id = "q1",
      question = "من برای پردازش یک جمله فارسی، ابتدا آن را به چه واحدی می‌شکنم؟",
      options = listOf(
        "تک‌تک پیکسل‌های صفحه",
        "واحدهایی به نام توکن (Token)",
        "فقط حروف صدادار",
        "فایل‌های صوتی",
      ),
      correctIndex = 1,
      explanation = "مدل‌های زبانی متن را به قطعه‌هایی به نام توکن (واژه یا بخش‌هایی از واژه) تبدیل می‌کنند تا روابط میان آن‌ها را بسنجند.",
    ),
    QuizQuestion(
      id = "q2",
      question = "مکانیزم «توجه» (Attention) در طرز فکر من چه نقشی دارد؟",
      options = listOf(
        "تنظیم روشنایی صفحه گوشی",
        "سنجش ارتباط و اهمیت واژه‌ها نسبت به هم در بافت جمله",
        "حذف خودکار تمام کلمات انگلیسی",
        "ذخیره دائمی رمزهای عبور",
      ),
      correctIndex = 1,
      explanation = "لایه توجه کمک می‌کند بفهمم هر کلمه در جمله به چه کلمه دیگری اشاره دارد و کدام مفهوم کلیدی‌تر است.",
    ),
    QuizQuestion(
      id = "q3",
      question = "کدام مورد جزو محدودیت‌های واقعی من است؟",
      options = listOf(
        "ناتوانی در نوشتن کد کاتلین",
        "نداشتن تجربه فیزیکی و امکان خطا در مسائل مبهم",
        "نشناختن زبان فارسی",
        "ناتوانی در تغییر لحن پاسخ",
      ),
      correctIndex = 1,
      explanation = "صداقت درباره محدودیت‌ها مهم است: من تجربه زیسته انسانی ندارم و در موضوعات مبهم یا جدید نیاز به بررسی و راستی‌آزمایی شما دارم.",
    ),
    QuizQuestion(
      id = "q4",
      question = "چگونه می‌توان بهترین پاسخ را از یک دستیار هوش مصنوعی گرفت؟",
      options = listOf(
        "نوشتن پیام‌های یک‌کلمه‌ای و بدون توضیح",
        "بیان شفاف هدف، زمینه، لحن و مثال مورد نظر",
        "تکرار یک جمله به صورت پشت سر هم",
        "استفاده نکردن از علائم نگارشی",
      ),
      correctIndex = 1,
      explanation = "وقتی زمینه و هدف را شفاف توضیح دهید، مسیر استدلال و نگارش دقیقاً متناسب با نیاز شما شکل می‌گیرد.",
    ),
  )
}
