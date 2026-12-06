package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.FaqItem
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoseError
import com.example.viewmodel.AboutMeUiState

@Composable
fun QaQuizScreen(
  uiState: AboutMeUiState,
  onToggleFaq: (String) -> Unit,
  onSelectQuizOption: (Int) -> Unit,
  onAdvanceQuiz: () -> Unit,
  onRestartQuiz: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 680.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      item {
        Text(
          text = stringResource(R.string.qa_header),
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
      }

      items(uiState.faqItems, key = { it.id }) { item ->
        FaqCard(
          item = item,
          expanded = item.id in uiState.expandedFaqIds,
          onClick = { onToggleFaq(item.id) },
        )
      }

      item {
        Row(
          modifier = Modifier.padding(top = 8.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.Quiz,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
          )
          Text(
            text = stringResource(R.string.quiz_header),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
          )
        }
      }

      item {
        QuizSectionCard(
          uiState = uiState,
          onSelectOption = onSelectQuizOption,
          onAdvance = onAdvanceQuiz,
          onRestart = onRestartQuiz,
        )
      }

      item {
        Spacer(modifier = Modifier.height(12.dp))
      }
    }
  }
}

@Composable
private fun FaqCard(
  item: FaqItem,
  expanded: Boolean,
  onClick: () -> Unit,
) {
  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(
      width = if (expanded) 1.5.dp else 1.dp,
      color = if (expanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
    ),
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(20.dp))
      .clickable(onClick = onClick)
      .testTag("faq_card_${item.id}"),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.HelpOutline,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(20.dp),
        )
        Text(
          text = item.question,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
          modifier = Modifier.weight(1f),
        )
        Icon(
          imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
          contentDescription = stringResource(R.string.cd_expand_arrow),
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      AnimatedVisibility(
        visible = expanded,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut(),
      ) {
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Text(
            text = item.answer,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(12.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun QuizSectionCard(
  uiState: AboutMeUiState,
  onSelectOption: (Int) -> Unit,
  onAdvance: () -> Unit,
  onRestart: () -> Unit,
) {
  Card(
    shape = RoundedCornerShape(24.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      if (uiState.isQuizCompleted) {
        Column(
          modifier = Modifier.fillMaxWidth(),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.size(64.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.EmojiEvents,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(34.dp),
              )
            }
          }

          Text(
            text = stringResource(
              R.string.quiz_score_title,
              uiState.quizScore,
              uiState.quizQuestions.size,
            ),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
          )

          val feedback = when (uiState.quizScore) {
            uiState.quizQuestions.size -> "عالی! شما درک بسیار دقیقی از سازوکار و مرزهای هوش مصنوعی دارید."
            uiState.quizQuestions.size - 1 -> "بسیار خوب! تقریباً همه نکات کلیدی را درست تشخیص دادید."
            else -> "شروع خوبی بود! می‌توانید یک بار دیگر بخش‌های طرز فکر و توانایی‌ها را مرور کنید."
          }

          Text(
            text = feedback,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          Button(
            onClick = onRestart,
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("quiz_restart_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.Refresh,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = stringResource(R.string.quiz_restart),
              modifier = Modifier.padding(start = 8.dp),
            )
          }
        }
      } else {
        val question = uiState.currentQuizQuestion
        val progress = (uiState.currentQuizIndex + 1).toFloat() / uiState.quizQuestions.size

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "پرسش ${uiState.currentQuizIndex + 1} از ${uiState.quizQuestions.size}",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = "امتیاز: ${uiState.quizScore}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary,
          )
        }

        LinearProgressIndicator(
          progress = { progress },
          modifier = Modifier
            .fillMaxWidth()
            .height(6.dp)
            .clip(RoundedCornerShape(50)),
        )

        Text(
          text = question.question,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          question.options.forEachIndexed { index, optionText ->
            val selectedIdx = uiState.selectedOptionIndex
            val isAnswered = selectedIdx != null
            val isSelected = selectedIdx == index
            val isCorrect = index == question.correctIndex

            val containerColor = when {
              !isAnswered -> MaterialTheme.colorScheme.surfaceVariant
              isCorrect -> EmeraldSuccess.copy(alpha = 0.16f)
              isSelected && !isCorrect -> RoseError.copy(alpha = 0.16f)
              else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            }
            val borderColor = when {
              !isAnswered -> MaterialTheme.colorScheme.outlineVariant
              isCorrect -> EmeraldSuccess
              isSelected && !isCorrect -> RoseError
              else -> MaterialTheme.colorScheme.outlineVariant
            }

            Surface(
              shape = RoundedCornerShape(14.dp),
              color = containerColor,
              border = BorderStroke(if (isAnswered && (isCorrect || isSelected)) 1.5.dp else 1.dp, borderColor),
              modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .clip(RoundedCornerShape(14.dp))
                .clickable(enabled = !isAnswered) { onSelectOption(index) }
                .testTag("quiz_option_$index"),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = optionText,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.weight(1f),
                )
                if (isAnswered && isCorrect) {
                  Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = EmeraldSuccess,
                    modifier = Modifier.size(20.dp),
                  )
                } else if (isAnswered && isSelected && !isCorrect) {
                  Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = null,
                    tint = RoseError,
                    modifier = Modifier.size(20.dp),
                  )
                }
              }
            }
          }
        }

        AnimatedVisibility(visible = uiState.selectedOptionIndex != null) {
          Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Text(
                text = question.explanation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(12.dp),
              )
            }

            Button(
              onClick = onAdvance,
              modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("quiz_next_button"),
            ) {
              Text(
                text = if (uiState.currentQuizIndex == uiState.quizQuestions.lastIndex) {
                  stringResource(R.string.quiz_finish)
                } else {
                  stringResource(R.string.quiz_next)
                },
              )
            }
          }
        }
      }
    }
  }
}
