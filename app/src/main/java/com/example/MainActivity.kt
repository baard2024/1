package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.QuestionAnswer
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Fingerprint
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.QuestionAnswer
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.ui.screens.CapabilitiesScreen
import com.example.ui.screens.IdentityScreen
import com.example.ui.screens.QaQuizScreen
import com.example.ui.screens.ThinkingScreen
import com.example.ui.theme.AboutMeTheme
import com.example.viewmodel.AboutMeViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val viewModel: AboutMeViewModel = viewModel()
      val uiState by viewModel.uiState.collectAsStateWithLifecycle()

      CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        AboutMeTheme(darkTheme = uiState.isDarkTheme) {
          AboutMeApp(viewModel = viewModel)
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutMeApp(viewModel: AboutMeViewModel) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()

  BackHandler(enabled = uiState.currentTab != AppTab.IDENTITY) {
    viewModel.selectTab(AppTab.IDENTITY)
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavigationRail = maxWidth >= 600.dp

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      contentWindowInsets = WindowInsets.safeDrawing,
      topBar = {
        CenterAlignedTopAppBar(
          title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge,
              )
              Text(
                text = stringResource(R.string.app_subtitle),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          },
          actions = {
            IconButton(
              onClick = viewModel::toggleTheme,
              modifier = Modifier.testTag("theme_toggle_button"),
            ) {
              Icon(
                imageVector = if (uiState.isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                contentDescription = stringResource(R.string.cd_toggle_theme),
                tint = MaterialTheme.colorScheme.secondary,
              )
            }
          },
          colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onBackground,
          ),
        )
      },
      bottomBar = {
        if (!useNavigationRail) {
          NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            windowInsets = WindowInsets.navigationBars,
          ) {
            AppTab.entries.forEach { tab ->
              val selected = uiState.currentTab == tab
              NavigationBarItem(
                selected = selected,
                onClick = { viewModel.selectTab(tab) },
                icon = {
                  Icon(
                    imageVector = tabIcon(tab, selected),
                    contentDescription = stringResource(tab.titleRes),
                  )
                },
                label = {
                  Text(
                    text = stringResource(tab.titleRes),
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                  )
                },
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Surface(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
        color = MaterialTheme.colorScheme.background,
      ) {
        Row(modifier = Modifier.fillMaxSize()) {
          if (useNavigationRail) {
            NavigationRail(
              containerColor = MaterialTheme.colorScheme.surface,
              modifier = Modifier
                .fillMaxHeight()
                .windowInsetsPadding(WindowInsets.navigationBars),
            ) {
              Column(
                modifier = Modifier.padding(top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                AppTab.entries.forEach { tab ->
                  val selected = uiState.currentTab == tab
                  NavigationRailItem(
                    selected = selected,
                    onClick = { viewModel.selectTab(tab) },
                    icon = {
                      Icon(
                        imageVector = tabIcon(tab, selected),
                        contentDescription = stringResource(tab.titleRes),
                      )
                    },
                    label = {
                      Text(
                        text = stringResource(tab.titleRes),
                        style = MaterialTheme.typography.labelSmall,
                      )
                    },
                    modifier = Modifier.testTag(tab.testTag),
                  )
                }
              }
            }
          }

          Box(modifier = Modifier.weight(1f)) {
            Crossfade(
              targetState = uiState.currentTab,
              label = "tab_crossfade",
            ) { tab ->
              when (tab) {
                AppTab.IDENTITY -> IdentityScreen(
                  uiState = uiState,
                  onSelectPersona = viewModel::selectPersona,
                )
                AppTab.CAPABILITIES -> CapabilitiesScreen(
                  uiState = uiState,
                  onSelectCategory = viewModel::selectCapabilityCategory,
                  onToggleCapability = viewModel::toggleCapabilityExpanded,
                  onTokenizerInputChange = viewModel::updateTokenizerInput,
                  onSelectToneVariant = viewModel::selectToneVariant,
                  onCycleToneScenario = viewModel::cycleToneScenario,
                )
                AppTab.THINKING -> ThinkingScreen(
                  uiState = uiState,
                  onSelectStage = viewModel::selectReasoningStage,
                )
                AppTab.QA_QUIZ -> QaQuizScreen(
                  uiState = uiState,
                  onToggleFaq = viewModel::toggleFaq,
                  onSelectQuizOption = viewModel::selectQuizOption,
                  onAdvanceQuiz = viewModel::advanceQuiz,
                  onRestartQuiz = viewModel::restartQuiz,
                )
              }
            }
          }
        }
      }
    }
  }
}

private fun tabIcon(tab: AppTab, selected: Boolean): ImageVector {
  return when (tab) {
    AppTab.IDENTITY -> if (selected) Icons.Rounded.Fingerprint else Icons.Outlined.Fingerprint
    AppTab.CAPABILITIES -> if (selected) Icons.Rounded.AutoAwesome else Icons.Outlined.AutoAwesome
    AppTab.THINKING -> if (selected) Icons.Rounded.Psychology else Icons.Outlined.Psychology
    AppTab.QA_QUIZ -> if (selected) Icons.Rounded.QuestionAnswer else Icons.Outlined.QuestionAnswer
  }
}
