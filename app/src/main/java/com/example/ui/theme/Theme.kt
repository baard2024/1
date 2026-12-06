package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val CosmicDarkColorScheme = darkColorScheme(
  primary = TealGlow,
  onPrimary = MidnightBg,
  primaryContainer = TealDarkContainer,
  onPrimaryContainer = TealGlow,
  secondary = AmberSpark,
  onSecondary = MidnightBg,
  secondaryContainer = AmberDarkContainer,
  onSecondaryContainer = AmberSpark,
  tertiary = IndigoAura,
  onTertiary = MidnightBg,
  tertiaryContainer = IndigoDarkContainer,
  onTertiaryContainer = IndigoAura,
  background = MidnightBg,
  onBackground = MidnightOnSurface,
  surface = MidnightSurface,
  onSurface = MidnightOnSurface,
  surfaceVariant = MidnightSurfaceVariant,
  onSurfaceVariant = MidnightOnSurfaceMuted,
  outline = MidnightCardBorder,
  outlineVariant = MidnightCardBorder.copy(alpha = 0.5f),
)

private val DaylightLightColorScheme = lightColorScheme(
  primary = DeepTeal,
  onPrimary = Color.White,
  primaryContainer = TealLightContainer,
  onPrimaryContainer = DeepTeal,
  secondary = DeepAmber,
  onSecondary = Color.White,
  secondaryContainer = AmberLightContainer,
  onSecondaryContainer = DeepAmber,
  tertiary = DeepIndigo,
  onTertiary = Color.White,
  tertiaryContainer = IndigoLightContainer,
  onTertiaryContainer = DeepIndigo,
  background = IvoryBg,
  onBackground = IvoryOnSurface,
  surface = IvorySurface,
  onSurface = IvoryOnSurface,
  surfaceVariant = IvorySurfaceVariant,
  onSurfaceVariant = IvoryOnSurfaceMuted,
  outline = IvoryCardBorder,
  outlineVariant = IvoryCardBorder.copy(alpha = 0.7f),
)

val AboutMeShapes = Shapes(
  small = RoundedCornerShape(10.dp),
  medium = RoundedCornerShape(16.dp),
  large = RoundedCornerShape(24.dp),
  extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun AboutMeTheme(
  darkTheme: Boolean = true,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) CosmicDarkColorScheme else DaylightLightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AboutMeTypography,
    shapes = AboutMeShapes,
    content = content,
  )
}
