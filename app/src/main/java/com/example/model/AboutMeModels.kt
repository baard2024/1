package com.example.model

import androidx.annotation.StringRes
import com.example.R

enum class AppTab(@StringRes val titleRes: Int, val testTag: String) {
  IDENTITY(R.string.tab_identity, "nav_tab_identity"),
  CAPABILITIES(R.string.tab_capabilities, "nav_tab_capabilities"),
  THINKING(R.string.tab_thinking, "nav_tab_thinking"),
  QA_QUIZ(R.string.tab_qa, "nav_tab_qa"),
}

enum class PersonaMode(
  val id: String,
  val label: String,
  val subtitle: String,
  val samplePrompt: String,
  val sampleReply: String,
  val motto: String,
) {
  TECHNICAL(
    id = "technical",
    label = "فنی و دقیق",
    subtitle = "ساختاریافته، شفاف و متمرکز بر جزئیات مهندسی",
    samplePrompt = "چطور یک سیستم را مقیاس‌پذیر طراحی کنم؟",
    sampleReply = "مسئله را به سه لایه تقسیم می‌کنیم: جداسازی وضعیت (Stateless Services)، کش‌گذاری چندسطحی و صف پیام‌های ناهمگام برای جلوگیری از گلوگاه.",
    motto = "دقت در ساختار، سرعت در اجرا",
  ),
  CREATIVE(
    id = "creative",
    label = "خلاق و شاعرانه",
    subtitle = "تصویرسازی ذهنی، استعاره و ایده‌های نو",
    samplePrompt = "هوش مصنوعی را در یک جمله توصیف کن.",
    sampleReply = "آینه‌ای از هزاران کتاب و گفت‌وگوی بشری که نورِ پرسش‌های شما را می‌گیرد و به شکل ایده‌های تازه بازمی‌تاباند.",
    motto = "واژه‌ها پل میان منطق و خیال‌اند",
  ),
  CONCISE(
    id = "concise",
    label = "خلاصه و سریع",
    subtitle = "مستقیم سر اصل مطلب، بدون حاشیه",
    samplePrompt = "بهترین راه یادگیری کاتلین چیست؟",
    sampleReply = "۱) مبانی نحو کاتلین ۲) ساخت یک صفحه ساده با Jetpack Compose ۳) تمرین مدیریت وضعیت با StateFlow.",
    motto = "کم‌ترین واژه، بیشترین اثر",
  ),
  MENTOR(
    id = "mentor",
    label = "آموزگار صبور",
    subtitle = "گام‌به‌گام، همراه با مثال‌های ملموس",
    samplePrompt = "تفاوت هم‌زمانی و موازی‌سازی چیست؟",
    sampleReply = "تصور کنید یک آشپز هم‌زمان حواسش به سوپ و سالاد است (هم‌زمانی)؛ اما دو آشپز که هم‌زمان دو غذا می‌پزند (موازی‌سازی)!",
    motto = "هیچ پرسشی ساده یا بی‌اهمیت نیست",
  ),
}

data class CorePrinciple(
  val id: String,
  val title: String,
  val description: String,
  val badge: String,
)

enum class CapabilityCategory(val id: String, val label: String) {
  ALL("all", "همه"),
  CODING("coding", "برنامه‌نویسی"),
  LANGUAGE("language", "زبان و ادبیات"),
  LOGIC("logic", "تحلیل و منطق"),
  CREATIVITY("creativity", "ایده‌پردازی"),
}

data class CapabilityItem(
  val id: String,
  val category: CapabilityCategory,
  val title: String,
  val summary: String,
  val detailExample: String,
  val codePreview: String? = null,
)

data class TokenSegment(
  val text: String,
  val attentionWeight: Float,
  val roleLabel: String,
)

enum class ToneVariant(val id: String, val label: String) {
  FORMAL("formal", "رسمی"),
  FRIENDLY("friendly", "دوستانه"),
  KOTLIN("kotlin", "کد کاتلین"),
}

data class ToneScenario(
  val id: String,
  val baseMeaning: String,
  val outputs: Map<ToneVariant, String>,
)

data class ReasoningStage(
  val stepNumber: Int,
  val title: String,
  val shortTag: String,
  val explanation: String,
  val innerSnapshot: String,
)

data class LimitationItem(
  val id: String,
  val title: String,
  val explanation: String,
)

data class FaqItem(
  val id: String,
  val question: String,
  val answer: String,
)

data class QuizQuestion(
  val id: String,
  val question: String,
  val options: List<String>,
  val correctIndex: Int,
  val explanation: String,
)
