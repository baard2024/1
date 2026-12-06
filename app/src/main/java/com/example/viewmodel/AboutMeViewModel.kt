package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.AboutMeRepository
import com.example.model.AppTab
import com.example.model.CapabilityCategory
import com.example.model.CapabilityItem
import com.example.model.CorePrinciple
import com.example.model.FaqItem
import com.example.model.LimitationItem
import com.example.model.PersonaMode
import com.example.model.QuizQuestion
import com.example.model.ReasoningStage
import com.example.model.TokenSegment
import com.example.model.ToneScenario
import com.example.model.ToneVariant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AboutMeUiState(
  val currentTab: AppTab = AppTab.IDENTITY,
  val isDarkTheme: Boolean = true,
  val selectedPersona: PersonaMode = PersonaMode.TECHNICAL,
  val corePrinciples: List<CorePrinciple> = AboutMeRepository.corePrinciples,

  // Capabilities & Lab
  val selectedCategory: CapabilityCategory = CapabilityCategory.ALL,
  val allCapabilities: List<CapabilityItem> = AboutMeRepository.capabilities,
  val expandedCapabilityId: String? = AboutMeRepository.capabilities.firstOrNull()?.id,
  val tokenizerInput: String = AboutMeRepository.presetTokenizerInputs.first(),
  val tokens: List<TokenSegment> = AboutMeRepository.tokenizeText(AboutMeRepository.presetTokenizerInputs.first()),
  val selectedToneScenarioIndex: Int = 0,
  val selectedToneVariant: ToneVariant = ToneVariant.FRIENDLY,

  // Thinking
  val reasoningStages: List<ReasoningStage> = AboutMeRepository.reasoningStages,
  val activeReasoningIndex: Int = 0,
  val limitations: List<LimitationItem> = AboutMeRepository.limitations,

  // Q&A & Quiz
  val faqItems: List<FaqItem> = AboutMeRepository.faqItems,
  val expandedFaqIds: Set<String> = setOf(AboutMeRepository.faqItems.first().id),
  val quizQuestions: List<QuizQuestion> = AboutMeRepository.quizQuestions,
  val currentQuizIndex: Int = 0,
  val selectedOptionIndex: Int? = null,
  val quizScore: Int = 0,
  val isQuizCompleted: Boolean = false,
) {
  val filteredCapabilities: List<CapabilityItem>
    get() = if (selectedCategory == CapabilityCategory.ALL) {
      allCapabilities
    } else {
      allCapabilities.filter { it.category == selectedCategory }
    }

  val activeToneScenario: ToneScenario
    get() = AboutMeRepository.toneScenarios[selectedToneScenarioIndex]

  val activeReasoningStage: ReasoningStage
    get() = reasoningStages[activeReasoningIndex]

  val currentQuizQuestion: QuizQuestion
    get() = quizQuestions[currentQuizIndex]
}

class AboutMeViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(AboutMeUiState())
  val uiState: StateFlow<AboutMeUiState> = _uiState.asStateFlow()

  fun selectTab(tab: AppTab) {
    _uiState.update { it.copy(currentTab = tab) }
  }

  fun toggleTheme() {
    _uiState.update { it.copy(isDarkTheme = !it.isDarkTheme) }
  }

  fun selectPersona(persona: PersonaMode) {
    _uiState.update { it.copy(selectedPersona = persona) }
  }

  fun selectCapabilityCategory(category: CapabilityCategory) {
    _uiState.update { state ->
      val filtered = if (category == CapabilityCategory.ALL) {
        state.allCapabilities
      } else {
        state.allCapabilities.filter { it.category == category }
      }
      val keepExpanded = filtered.any { it.id == state.expandedCapabilityId }
      state.copy(
        selectedCategory = category,
        expandedCapabilityId = if (keepExpanded) state.expandedCapabilityId else filtered.firstOrNull()?.id,
      )
    }
  }

  fun toggleCapabilityExpanded(id: String) {
    _uiState.update { state ->
      state.copy(expandedCapabilityId = if (state.expandedCapabilityId == id) null else id)
    }
  }

  fun updateTokenizerInput(text: String) {
    val capped = if (text.length > 140) text.take(140) else text
    _uiState.update {
      it.copy(
        tokenizerInput = capped,
        tokens = AboutMeRepository.tokenizeText(capped),
      )
    }
  }

  fun selectToneVariant(variant: ToneVariant) {
    _uiState.update { it.copy(selectedToneVariant = variant) }
  }

  fun cycleToneScenario() {
    _uiState.update { state ->
      val nextIndex = (state.selectedToneScenarioIndex + 1) % AboutMeRepository.toneScenarios.size
      state.copy(selectedToneScenarioIndex = nextIndex)
    }
  }

  fun selectReasoningStage(index: Int) {
    _uiState.update { state ->
      state.copy(activeReasoningIndex = index.coerceIn(0, state.reasoningStages.lastIndex))
    }
  }

  fun toggleFaq(id: String) {
    _uiState.update { state ->
      val updated = if (id in state.expandedFaqIds) {
        state.expandedFaqIds - id
      } else {
        state.expandedFaqIds + id
      }
      state.copy(expandedFaqIds = updated)
    }
  }

  fun selectQuizOption(optionIndex: Int) {
    _uiState.update { state ->
      if (state.selectedOptionIndex != null || state.isQuizCompleted) {
        state
      } else {
        val isCorrect = optionIndex == state.currentQuizQuestion.correctIndex
        state.copy(
          selectedOptionIndex = optionIndex,
          quizScore = if (isCorrect) state.quizScore + 1 else state.quizScore,
        )
      }
    }
  }

  fun advanceQuiz() {
    _uiState.update { state ->
      if (state.currentQuizIndex < state.quizQuestions.lastIndex) {
        state.copy(
          currentQuizIndex = state.currentQuizIndex + 1,
          selectedOptionIndex = null,
        )
      } else {
        state.copy(isQuizCompleted = true)
      }
    }
  }

  fun restartQuiz() {
    _uiState.update {
      it.copy(
        currentQuizIndex = 0,
        selectedOptionIndex = null,
        quizScore = 0,
        isQuizCompleted = false,
      )
    }
  }
}
