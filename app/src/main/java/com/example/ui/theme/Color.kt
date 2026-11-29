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

// Core Artisanal Palette - Nocturnal Dark (Stitch Dark Mode Tokens)
val ForestCharcoalBackground = Color(0xFF0E1511)
val NocturnalSurfaceLowest = Color(0xFF09100C)
val NocturnalSurfaceLow = Color(0xFF161D19)
val DeepPineSurface = Color(0xFF1A211D)
val ElevatedPineContainer = Color(0xFF242C27)
val ElevatedPineHigh = Color(0xFF2F3632)
val BorderDark = Color(0xFF2F3632)
val OutlineVariantDark = Color(0xFF55433D)
val CreamTextPrimaryDark = Color(0xFFDDE4DD)
val StoneTextSecondaryDark = Color(0xFFDBC1B9)
val OliveAccentDark = Color(0xFFBACCB0)
val TerracottaDark = Color(0xFFD57757)
val TerracottaPeachDark = Color(0xFFFFB59D)
val OnTerracottaDark = Color(0xFF390C00)
val SageDark = Color(0xFFBACCB0)
val BrassDark = Color(0xFFE2C37F)
val BrassContainerDark = Color(0xFFA98D4F)
val OnBrassContainerDark = Color(0xFF362700)
val SageBgDark = Color(0xFF3E4D38)
val ErrorDark = Color(0xFFFFB4AB)

@Immutable
data class PizzabiPalette(
  val background: Color,
  val surface: Color,
  val surfaceContainer: Color,
  val surfaceElevated: Color,
  val surfaceLow: Color,
  val surfaceLowest: Color,
  val borderSubtle: Color,
  val textPrimary: Color,
  val textSecondary: Color,
  val brandOlive: Color,
  val brandOliveSoft: Color,
  val brandOliveText: Color,
  val terracotta: Color,
  val terracottaAccent: Color,
  val onTerracotta: Color,
  val terracottaSoft: Color,
  val brass: Color,
  val brassSoft: Color,
  val brassContainer: Color,
  val onBrassContainer: Color,
  val sage: Color,
  val sageSoft: Color,
  val neutralPending: Color,
  val errorText: Color,
  val isDark: Boolean,
)

val LightPizzabiPalette =
  PizzabiPalette(
    background = WarmCreamBackground,
    surface = PureWhiteSurface,
    surfaceContainer = WarmSandContainer,
    surfaceElevated = PureWhiteSurface,
    surfaceLow = WarmSandContainer,
    surfaceLowest = WarmCreamBackground,
    borderSubtle = SubtleBorderLight,
    textPrimary = EspressoTextPrimary,
    textSecondary = WarmTaupeTextSecondary,
    brandOlive = DeepOliveBrand,
    brandOliveSoft = DeepOliveSoft,
    brandOliveText = DeepOliveBrand,
    terracotta = TerracottaCta,
    terracottaAccent = TerracottaCta,
    onTerracotta = Color.White,
    terracottaSoft = TerracottaSoft,
    brass = BrassAccent,
    brassSoft = BrassSoft,
    brassContainer = BrassSoft,
    onBrassContainer = Color(0xFF5D4202),
    sage = SageAccent,
    sageSoft = SageSoft,
    neutralPending = NeutralPendingLight,
    errorText = TerracottaCta,
    isDark = false,
  )

val DarkPizzabiPalette =
  PizzabiPalette(
    background = ForestCharcoalBackground,
    surface = DeepPineSurface,
    surfaceContainer = ElevatedPineContainer,
    surfaceElevated = ElevatedPineHigh,
    surfaceLow = NocturnalSurfaceLow,
    surfaceLowest = NocturnalSurfaceLowest,
    borderSubtle = BorderDark,
    textPrimary = CreamTextPrimaryDark,
    textSecondary = StoneTextSecondaryDark,
    brandOlive = DeepOliveBrand,
    brandOliveSoft = SageBgDark,
    brandOliveText = OliveAccentDark,
    terracotta = TerracottaDark,
    terracottaAccent = TerracottaPeachDark,
    onTerracotta = OnTerracottaDark,
    terracottaSoft = Color(0xFF36221C),
    brass = BrassDark,
    brassSoft = ElevatedPineContainer,
    brassContainer = BrassContainerDark,
    onBrassContainer = OnBrassContainerDark,
    sage = SageDark,
    sageSoft = SageBgDark,
    neutralPending = ElevatedPineHigh,
    errorText = ErrorDark,
    isDark = true,
  )

val LocalPizzabiColors = staticCompositionLocalOf { LightPizzabiPalette }
