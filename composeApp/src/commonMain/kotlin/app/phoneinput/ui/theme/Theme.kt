package app.phoneinput.ui.theme

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Digital FM palette. Violet is primary, pink is the secondary accent, and cyan is the
 * broadcast/live highlight. Warning and error states use blue-violet shades as well.
 */
object PmColors {
    val Bg = Color(0xFF0B0D13)
    val Surface = Color(0xFF12151B)
    val Surface2 = Color(0xFF212632)
    val Surface3 = Color(0xFF292F3D)
    val Border = Color(0xFF252B38)
    val BorderStrong = Color(0xFF3A4152)
    val Text = Color(0xFFF3F6FA)
    val TextBody = Color(0xFFD0D6E0)
    val TextMuted = Color(0xFFA3ACBC)
    val TextFaint = Color(0xFF7E899F)

    val Accent = Color(0xFF6D7AF5)
    val AccentSoft = Color(0xFFAAB8FF)
    val OnAccent = Color(0xFFFFFFFF)
    val AccentBg = Color(0xFF1B2143)
    val AccentLine = Color(0xFF3B4A88)
    /** Card fill while the mic is live. */
    val LiveBg = Color(0xFF15101F)

    val Iris = Color(0xFF8798FF)
    val IrisSoft = Color(0xFFC0C9FF)
    val OnIris = Color(0xFF10183B)
    val IrisBg = Color(0xFF1D264C)
    val IrisLine = Color(0xFF445894)

    val Cyan = Color(0xFF19D4E6)
    val CyanSoft = Color(0xFF8DEBF3)
    val OnCyan = Color(0xFF06252B)
    val CyanBg = Color(0xFF102B31)
    val CyanLine = Color(0xFF235861)

    val Warn = Color(0xFF8EB4FF)
    val OnWarn = Color(0xFF0B1A34)
    val WarnBg = Color(0xFF17233F)
    val WarnLine = Color(0xFF395483)

    val Danger = Color(0xFFA18CFF)
    val DangerBg = Color(0xFF1B1838)
    val DangerLine = Color(0xFF51438E)

    val SwitchOffBorder = BorderStrong
    /** Floating navigation dock. */
    val Dock = Color(0xDB11151D)
    val DockLine = Color(0xFF2A3040)
}

/** Corner radii: key, control, tile, hero. Chips are fully round. */
object PmRadius {
    val Key = 12.dp
    val Control = 16.dp
    val Tile = 22.dp
    val Hero = 28.dp
}

/**
 * Motion tokens (System & motion board). Only transform and alpha animate; touch surfaces never
 * animate under the finger. Everything is skipped when the system removes animations
 * (Compose honours the animator duration scale on Android).
 */
object PmMotion {
    /** Screens and cards rising in. */
    fun <T> enter() = spring<T>(dampingRatio = 0.8f, stiffness = 380f)
    fun enterOffset() = spring(dampingRatio = 0.8f, stiffness = 380f, visibilityThreshold = IntOffset(1, 1))
    fun <T> fade() = tween<T>(durationMillis = 220, easing = FastOutSlowInEasing)
    fun <T> exit() = tween<T>(durationMillis = 140, easing = FastOutSlowInEasing)
    /** Press feedback: scale 0.96 while held. */
    fun <T> press() = spring<T>(dampingRatio = 0.5f, stiffness = Spring.StiffnessHigh)
    /** Switch knob, with a small overshoot. */
    fun <T> knob() = spring<T>(dampingRatio = 0.6f, stiffness = 800f)
    /** Segmented-control indicator and the nav dock pill. */
    fun <T> slide() = spring<T>(dampingRatio = 0.75f, stiffness = 500f)
    fun <T> color() = tween<T>(durationMillis = 250)
    /** Level meter smoothing. */
    fun <T> meter() = spring<T>(dampingRatio = 1f, stiffness = 1500f)
    const val STAGGER_MS = 50
    const val STAGGER_MAX = 6
    const val PRESS_SCALE = 0.96f
}

@Immutable
class PmFonts(val display: FontFamily, val body: FontFamily, val mono: FontFamily)

/** Space Grotesk (display), Inter (UI), JetBrains Mono (numbers); bundled under src/commonFonts. */
@Composable
expect fun loadPmFonts(): PmFonts

val LocalPmFonts = staticCompositionLocalOf { PmFonts(FontFamily.SansSerif, FontFamily.SansSerif, FontFamily.Monospace) }

/** Numbers (latency, dBFS, addresses, shortcuts). */
val PmMono: FontFamily @Composable get() = LocalPmFonts.current.mono

/** Headlines and big titles. */
val PmDisplay: FontFamily @Composable get() = LocalPmFonts.current.display

@Composable
fun PhoneInputTheme(content: @Composable () -> Unit) {
    val fonts = loadPmFonts()
    val body = fonts.body
    val typography = Typography(
        displaySmall = TextStyle(fontFamily = fonts.display, fontSize = 34.sp, lineHeight = 38.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.6).sp),
        headlineSmall = TextStyle(fontFamily = fonts.display, fontSize = 24.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.3).sp),
        titleLarge = TextStyle(fontFamily = fonts.display, fontSize = 20.sp, fontWeight = FontWeight.Bold),
        titleMedium = TextStyle(fontFamily = body, fontSize = 16.sp, fontWeight = FontWeight.SemiBold),
        bodyLarge = TextStyle(fontFamily = body, fontSize = 16.sp, lineHeight = 24.sp),
        bodyMedium = TextStyle(fontFamily = body, fontSize = 14.sp, lineHeight = 21.sp),
        bodySmall = TextStyle(fontFamily = body, fontSize = 13.sp, lineHeight = 19.sp),
        labelLarge = TextStyle(fontFamily = body, fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
        labelMedium = TextStyle(fontFamily = body, fontSize = 13.sp, fontWeight = FontWeight.SemiBold),
        labelSmall = TextStyle(fontFamily = body, fontSize = 12.sp, fontWeight = FontWeight.Medium),
    )
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = PmColors.Accent,
            onPrimary = PmColors.OnAccent,
            primaryContainer = PmColors.AccentBg,
            onPrimaryContainer = PmColors.AccentSoft,
            secondary = PmColors.Iris,
            onSecondary = PmColors.OnIris,
            secondaryContainer = PmColors.IrisBg,
            onSecondaryContainer = PmColors.IrisSoft,
            tertiary = PmColors.Cyan,
            onTertiary = PmColors.OnCyan,
            tertiaryContainer = PmColors.CyanBg,
            onTertiaryContainer = PmColors.CyanSoft,
            background = PmColors.Bg,
            onBackground = PmColors.Text,
            surface = PmColors.Surface,
            onSurface = PmColors.Text,
            surfaceVariant = PmColors.Surface2,
            onSurfaceVariant = PmColors.TextMuted,
            surfaceContainerLowest = PmColors.Bg,
            surfaceContainerLow = PmColors.Surface,
            surfaceContainer = PmColors.Surface,
            surfaceContainerHigh = PmColors.Surface2,
            surfaceContainerHighest = PmColors.Surface3,
            outline = PmColors.BorderStrong,
            outlineVariant = PmColors.Border,
            error = PmColors.Danger,
            errorContainer = PmColors.DangerBg,
        ),
        typography = typography,
    ) {
        CompositionLocalProvider(LocalPmFonts provides fonts) {
            ProvideTextStyle(TextStyle(fontFamily = body), content)
        }
    }
}
