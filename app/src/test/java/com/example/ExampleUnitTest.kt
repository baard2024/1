package com.example

import com.example.model.AppTab
import com.example.model.CapabilityCategory
import com.example.model.PersonaMode
import com.example.viewmodel.AboutMeViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun viewmodelUpdatesPersonaTokenizerAndQuizScore() {
    val viewModel = AboutMeViewModel()

    viewModel.selectTab(AppTab.CAPABILITIES)
    assertEquals(AppTab.CAPABILITIES, viewModel.uiState.value.currentTab)

    viewModel.selectPersona(PersonaMode.CREATIVE)
    assertEquals(PersonaMode.CREATIVE, viewModel.uiState.value.selectedPersona)

    viewModel.selectCapabilityCategory(CapabilityCategory.CODING)
    assertTrue(
      viewModel.uiState.value.filteredCapabilities.all { it.category == CapabilityCategory.CODING },
    )

    viewModel.updateTokenizerInput("سلام کاتلین!")
    assertTrue(viewModel.uiState.value.tokens.size >= 3)

    val correctIndex = viewModel.uiState.value.currentQuizQuestion.correctIndex
    viewModel.selectQuizOption(correctIndex)
    assertEquals(1, viewModel.uiState.value.quizScore)
  }
}
