package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Core Artisanal Palette - Light
val WarmCreamBackground = Color(0xFFF7F3EA)
val PureWhiteSurface = Color(0xFFFFFFFF)
val WarmSandContainer = Color(0xFFF0ECE2)
val SubtleBorderLight = Color(0xFFE7E0D4)
val EspressoTextPrimary = Color(0xFF30251F)
val WarmTaupeTextSecondary = Color(0xFF756D63)
val DeepOliveBrand = Color(0xFF263A30)
val DeepOliveLight = Color(0xFF3B5245)
val DeepOliveSoft = Color(0xFFEAF0EC)
val TerracottaCta = Color(0xFFC65B3D)
val TerracottaHover = Color(0xFFB34E32)
val TerracottaSoft = Color(0xFFFBF0ED)
val BrassAccent = Color(0xFFC6A15B)
val BrassSoft = Color(0xFFF7F0E3)
val SageAccent = Color(0xFF52734F)
val SageMuted = Color(0xFF84947B)
val SageSoft = Color(0xFFEEF2EB)
val NeutralPendingLight = Color(0xFFD6CEC2)

// Core Artisanal Palette - Dark
val ForestCharcoalBackground = Color(0xFF141B17)
val DeepPineSurface = Color(0xFF1D2721)
val ElevatedPineContainer = Color(0xFF253128)
val ElevatedPineHigh = Color(0xFF2B382E)
val BorderDark = Color(0xFF38443A)
val CreamTextPrimaryDark = Color(0xFFF4F0E7)
val StoneTextSecondaryDark = Color(0xFFB8B5A9)
val OliveAccentDark = Color(0xFFA8B99E)
val TerracottaDark = Color(0xFFD47656)
val SageDark = Color(0xFF91B18A)
val BrassDark = Color(0xFFD6B875)
val SageBgDark = Color(0xFF203126)

@Immutable
data class PizzabiPalette(
  val background: Color,
  val surface: Color,
  val surfaceContainer: Color,
  val surfaceElevated: Color,
  val borderSubtle: Color,
  val textPrimary: Color,
  val textSecondary: Color,
  val brandOlive: Color,
  val brandOliveSoft: Color,
  val brandOliveText: Color,
  val terracotta: Color,
  val terracottaSoft: Color,
  val brass: Color,
  val brassSoft: Color,
  val sage: Color,
  val sageSoft: Color,
  val neutralPending: Color,
  val isDark: Boolean,
)

val LightPizzabiPalette =
  PizzabiPalette(
    background = WarmCreamBackground,
    surface = PureWhiteSurface,
    surfaceContainer = WarmSandContainer,
    surfaceElevated = PureWhiteSurface,
    borderSubtle = SubtleBorderLight,
    textPrimary = EspressoTextPrimary,
    textSecondary = WarmTaupeTextSecondary,
    brandOlive = DeepOliveBrand,
    brandOliveSoft = DeepOliveSoft,
    brandOliveText = DeepOliveBrand,
    terracotta = TerracottaCta,
    terracottaSoft = TerracottaSoft,
    brass = BrassAccent,
    brassSoft = BrassSoft,
    sage = SageAccent,
    sageSoft = SageSoft,
    neutralPending = NeutralPendingLight,
    isDark = false,
  )

val DarkPizzabiPalette =
  PizzabiPalette(
    background = ForestCharcoalBackground,
    surface = DeepPineSurface,
    surfaceContainer = ElevatedPineContainer,
    surfaceElevated = ElevatedPineHigh,
    borderSubtle = BorderDark,
    textPrimary = CreamTextPrimaryDark,
    textSecondary = StoneTextSecondaryDark,
    brandOlive = DeepOliveBrand,
    brandOliveSoft = SageBgDark,
    brandOliveText = OliveAccentDark,
    terracotta = TerracottaDark,
    terracottaSoft = Color(0xFF36221C),
    brass = BrassDark,
    brassSoft = ElevatedPineContainer,
    sage = SageDark,
    sageSoft = SageBgDark,
    neutralPending = BorderDark,
    isDark = true,
  )

val LocalPizzabiColors = staticCompositionLocalOf { LightPizzabiPalette }
