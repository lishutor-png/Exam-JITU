package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Immutable
data class ExamGuardBrandColors(
    val headerStart: Color = JituRedDark,
    val headerEnd: Color = JituRedPrimary,
    val headerContent: Color = Color.White,
    val ctaContainer: Color = JituRedPrimary,
    val ctaContent: Color = Color.White,
    val logoPrimary: Color = JituRedPrimary,
    val logoDeep: Color = JituRedDark,
    val accentBlue: Color = JituBlueAccent,
    val accentBlueLight: Color = JituBlueLight,
    val accentBlueContainer: Color = JituBlueContainer,
    val onAccentBlueContainer: Color = OnJituBlueContainer
)

val LocalExamGuardBrandColors = staticCompositionLocalOf { ExamGuardBrandColors() }

val MaterialTheme.brandColors: ExamGuardBrandColors
    @Composable
    @ReadOnlyComposable
    get() = LocalExamGuardBrandColors.current

private val ExamGuardLightColorScheme = lightColorScheme(
    primary = JituRedPrimary,
    onPrimary = Color.White,
    primaryContainer = JituRedContainer,
    onPrimaryContainer = OnJituRedContainer,
    secondary = JituBlueAccent,
    onSecondary = Color.White,
    secondaryContainer = JituBlueContainer,
    onSecondaryContainer = OnJituBlueContainer,
    tertiary = SecureEmerald,
    onTertiary = Color.White,
    tertiaryContainer = SecureEmeraldContainer,
    onTertiaryContainer = OnSecureEmeraldContainer,
    background = CleanWhiteBackground,
    onBackground = CleanTextPrimary,
    surface = CleanWhiteSurface,
    onSurface = CleanTextPrimary,
    surfaceVariant = CleanSurfaceVariant,
    onSurfaceVariant = CleanTextSecondary,
    outline = CleanOutline,
    error = AlertCrimson,
    onError = Color.White,
    errorContainer = AlertCrimsonContainer,
    onErrorContainer = OnAlertCrimsonContainer
)

private val ExamGuardDarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiary,
    onTertiary = DarkOnTertiary,
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = Color(0xFF3F3336),
    error = DarkError,
    onError = DarkOnError,
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkOnErrorContainer
)

val ExamGuardShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ExamGuardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> ExamGuardDarkColorScheme
        else -> ExamGuardLightColorScheme
    }

    val brandColors = ExamGuardBrandColors()

    CompositionLocalProvider(LocalExamGuardBrandColors provides brandColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ExamGuardTypography,
            shapes = ExamGuardShapes,
            content = content
        )
    }
}
