package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun NeuralPulseAvatarFrame(
  modifier: Modifier = Modifier,
  content: @Composable () -> Unit,
) {
  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary

  val infiniteTransition = rememberInfiniteTransition(label = "neural_avatar_pulse")
  val rotationAngle by infiniteTransition.animateFloat(
    initialValue = 0f,
    targetValue = 360f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 12000, easing = LinearEasing),
    ),
    label = "orbit_rotation",
  )
  val pulseScale by infiniteTransition.animateFloat(
    initialValue = 0.88f,
    targetValue = 1.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse,
    ),
    label = "pulse_scale",
  )

  Box(modifier = modifier, contentAlignment = Alignment.Center) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      val center = Offset(size.width / 2f, size.height / 2f)
      val outerRadius = (size.minDimension / 2f) * 0.96f * pulseScale
      val innerRadius = (size.minDimension / 2f) * 0.84f

      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(primary.copy(alpha = 0.25f), Color.Transparent),
          center = center,
          radius = outerRadius,
        ),
        radius = outerRadius,
        center = center,
      )

      drawCircle(
        brush = Brush.sweepGradient(
          colors = listOf(primary, tertiary, secondary, primary),
          center = center,
        ),
        radius = innerRadius,
        center = center,
        style = Stroke(width = 2.5.dp.toPx()),
      )

      val angleRad = Math.toRadians(rotationAngle.toDouble())
      val nodeX = center.x + innerRadius * cos(angleRad).toFloat()
      val nodeY = center.y + innerRadius * sin(angleRad).toFloat()
      drawCircle(
        color = secondary,
        radius = 4.5.dp.toPx(),
        center = Offset(nodeX, nodeY),
      )
    }
    content()
  }
}

@Composable
fun ReasoningFlowCanvas(
  stageCount: Int,
  activeIndex: Int,
  modifier: Modifier = Modifier,
) {
  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val outline = MaterialTheme.colorScheme.outline
  val surface = MaterialTheme.colorScheme.surfaceVariant

  val animatedProgress by animateFloatAsState(
    targetValue = if (stageCount <= 1) 1f else activeIndex.toFloat() / (stageCount - 1),
    animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
    label = "reasoning_progress",
  )

  Canvas(
    modifier = modifier
      .fillMaxWidth()
      .height(52.dp),
  ) {
    if (stageCount < 2) return@Canvas
    val horizontalPad = 24.dp.toPx()
    val usableWidth = (size.width - horizontalPad * 2).coerceAtLeast(1f)
    val yCenter = size.height / 2f

    // Base dashed path (right to left visually in RTL, index 0 on the right)
    drawLine(
      color = outline,
      start = Offset(horizontalPad, yCenter),
      end = Offset(size.width - horizontalPad, yCenter),
      strokeWidth = 3.dp.toPx(),
      cap = StrokeCap.Round,
      pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f),
    )

    // Active illuminated path from right-most node toward active node
    val startX = size.width - horizontalPad
    val activeX = startX - (usableWidth * animatedProgress)
    drawLine(
      brush = Brush.horizontalGradient(colors = listOf(secondary, primary)),
      start = Offset(startX, yCenter),
      end = Offset(activeX, yCenter),
      strokeWidth = 4.dp.toPx(),
      cap = StrokeCap.Round,
    )

    // Nodes positioned RTL (index 0 at right, last index at left)
    for (i in 0 until stageCount) {
      val fraction = i.toFloat() / (stageCount - 1)
      val x = startX - usableWidth * fraction
      val isPassed = i <= activeIndex
      val isCurrent = i == activeIndex

      if (isCurrent) {
        drawCircle(
          color = primary.copy(alpha = 0.25f),
          radius = 18.dp.toPx(),
          center = Offset(x, yCenter),
        )
      }

      drawCircle(
        color = if (isPassed) primary else surface,
        radius = if (isCurrent) 10.dp.toPx() else 7.dp.toPx(),
        center = Offset(x, yCenter),
      )

      if (!isPassed) {
        drawCircle(
          color = outline,
          radius = 7.dp.toPx(),
          center = Offset(x, yCenter),
          style = Stroke(width = 2.dp.toPx()),
        )
      }
    }
  }
}

@Composable
fun AttentionWeightBar(
  weight: Float,
  accentColor: Color,
  modifier: Modifier = Modifier,
) {
  val trackColor = MaterialTheme.colorScheme.surfaceVariant
  val animatedWeight by animateFloatAsState(
    targetValue = weight.coerceIn(0.05f, 1f),
    animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing),
    label = "attention_weight",
  )

  Canvas(
    modifier = modifier
      .fillMaxWidth()
      .height(6.dp),
  ) {
    val radius = CornerRadius(size.height / 2f, size.height / 2f)
    drawRoundRect(
      color = trackColor,
      topLeft = Offset.Zero,
      size = size,
      cornerRadius = radius,
    )
    val fillWidth = size.width * animatedWeight
    // Draw from right side for RTL visual harmony
    drawRoundRect(
      color = accentColor,
      topLeft = Offset(size.width - fillWidth, 0f),
      size = Size(fillWidth, size.height),
      cornerRadius = radius,
    )
  }
}
