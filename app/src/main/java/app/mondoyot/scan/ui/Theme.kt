package app.mondoyot.scan.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object Brand {
    // Mondoyot palette, same as the Mondoyot PDF desktop theme: cream paper, red accent, dark-brown ink.
    val Accent = Color(0xFFE8262A)
    val AccentDark = Color(0xFFC81E22)
    val AccentSoft = Color(0xFFFFE3DE)
    val Yellow = Color(0xFFFFC21A)
    val Navy = Color(0xFF1E120C)
    val Bg = Color(0xFFFFF6E5)
    val Panel = Color(0xFFFFFFFF)
    val Panel2 = Color(0xFFFFFBF2)
    val Line = Color(0xFFEADFC8)
    val Text = Color(0xFF1E120C)
    val Text2 = Color(0xFF3D2A20)
    val Muted = Color(0xFF7A6553)
    val Faint = Color(0xFFA8957F)
    val Green = Color(0xFF12A150)
    val GreenSoft = Color(0xFFDDF6E6)
    val GreenText = Color(0xFF0E7A3D)
    val Red = Color(0xFFDC2626)
    val RedSoft = Color(0xFFFDECEC)
    val Amber = Color(0xFFB45309)

    // tool tile colours, same family as Mondoyot PDF Desktop
    val TOcr = Color(0xFF0EA5C6)
    val TMerge = Color(0xFF6366F1)
    val TCompress = Color(0xFF16A34A)
    val TText = Color(0xFF64748B)
    val TImages = Color(0xFFDB2777)
    val TPdf = Color(0xFFDC2626)
}

private val scheme = lightColorScheme(
    primary = Brand.Accent,
    onPrimary = Color.White,
    primaryContainer = Brand.AccentSoft,
    onPrimaryContainer = Brand.Navy,
    secondary = Brand.Navy,
    onSecondary = Color.White,
    background = Brand.Bg,
    onBackground = Brand.Text,
    surface = Brand.Panel,
    onSurface = Brand.Text,
    surfaceVariant = Color(0xFFF5EDDC),
    onSurfaceVariant = Brand.Text2,
    surfaceContainer = Brand.Panel,
    surfaceContainerHigh = Brand.Panel,
    surfaceContainerHighest = Color(0xFFF5EDDC),
    surfaceContainerLow = Brand.Panel2,
    outline = Color(0xFFD9CBB0),
    outlineVariant = Brand.Line,
    error = Brand.Red,
)

private val type = Typography(
    headlineSmall = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.3).sp),
    titleLarge = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold),
    titleMedium = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold),
    titleSmall = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
    bodyLarge = TextStyle(fontSize = 15.sp, lineHeight = 21.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontSize = 12.5.sp, lineHeight = 17.sp),
    labelLarge = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
    labelMedium = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.SemiBold),
    labelSmall = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.6.sp),
)

@Composable
fun MondoyotTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = scheme, typography = type, content = content)
}
