package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val PizzabiLightColorScheme =
  lightColorScheme(
    primary = DeepOliveBrand,
    onPrimary = Color.White,
    primaryContainer = DeepOliveSoft,
    onPrimaryContainer = DeepOliveBrand,
    secondary = TerracottaCta,
    onSecondary = Color.White,
    secondaryContainer = TerracottaSoft,
    onSecondaryContainer = TerracottaCta,
    tertiary = BrassAccent,
    onTertiary = EspressoTextPrimary,
    tertiaryContainer = BrassSoft,
    onTertiaryContainer = EspressoTextPrimary,
    background = WarmCreamBackground,
    onBackground = EspressoTextPrimary,
    surface = PureWhiteSurface,
    onSurface = EspressoTextPrimary,
    surfaceVariant = WarmSandContainer,
    onSurfaceVariant = WarmTaupeTextSecondary,
    outline = SubtleBorderLight,
    outlineVariant = SubtleBorderLight,
  )

private val PizzabiDarkColorScheme =
  darkColorScheme(
    primary = OliveAccentDark,
    onPrimary = DeepOliveBrand,
    primaryContainer = ElevatedPineContainer,
    onPrimaryContainer = OliveAccentDark,
    secondary = TerracottaDark,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF36221C),
    onSecondaryContainer = TerracottaDark,
    tertiary = BrassDark,
    onTertiary = ForestCharcoalBackground,
    tertiaryContainer = ElevatedPineContainer,
    onTertiaryContainer = BrassDark,
    background = ForestCharcoalBackground,
    onBackground = CreamTextPrimaryDark,
    surface = DeepPineSurface,
    onSurface = CreamTextPrimaryDark,
    surfaceVariant = ElevatedPineContainer,
    onSurfaceVariant = StoneTextSecondaryDark,
    outline = BorderDark,
    outlineVariant = BorderDark,
  )

val PizzabiShapes =
  Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun PizzabiTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) PizzabiDarkColorScheme else PizzabiLightColorScheme
  val palette = if (darkTheme) DarkPizzabiPalette else LightPizzabiPalette

  CompositionLocalProvider(LocalPizzabiColors provides palette) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = PizzabiTypography,
      shapes = PizzabiShapes,
      content = content,
    )
  }
}

val MaterialTheme.pizzabiColors: PizzabiPalette
  @Composable get() = LocalPizzabiColors.current
