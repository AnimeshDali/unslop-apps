// The theme. Builds both schemes from Color.kt and applies the type and the shapes.
// Input  is the content to draw.
// Output is that content, inside MaterialTheme.
// Usage: wrap the whole app in LockTheme { ... }, in MainActivity and in any screenshot test.
//
// Dynamic color is left out on purpose. It would take the inks from the wallpaper, and the lock on the
// page is printed in these.
package com.animeshdali.appbudget.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Day = lightColorScheme(
    primary = Green, onPrimary = Cut, primaryContainer = Paper3, onPrimaryContainer = PaperText,
    secondary = Green, onSecondary = Cut, secondaryContainer = Paper3, onSecondaryContainer = PaperText,
    tertiary = Brick, onTertiary = Cut,
    background = Paper1, onBackground = PaperText, surface = Paper1, onSurface = PaperText,
    surfaceVariant = Paper3, onSurfaceVariant = PaperTextQuiet,
    surfaceContainerLowest = Paper0, surfaceContainerLow = Paper0, surfaceContainer = Paper2,
    surfaceContainerHigh = Paper2, surfaceContainerHighest = Paper3,
    outline = PaperTextQuiet, outlineVariant = PaperLine, error = Brick, onError = Cut,
)

private val Night = darkColorScheme(
    primary = GreenNight, onPrimary = Night0, primaryContainer = Night3, onPrimaryContainer = NightText,
    secondary = GreenNight, onSecondary = Night0, secondaryContainer = Night3, onSecondaryContainer = NightText,
    tertiary = BrickNight, onTertiary = Night0,
    background = Night1, onBackground = NightText, surface = Night1, onSurface = NightText,
    surfaceVariant = Night3, onSurfaceVariant = NightTextQuiet,
    surfaceContainerLowest = Night0, surfaceContainerLow = Night2, surfaceContainer = Night2,
    surfaceContainerHigh = Night2, surfaceContainerHighest = Night3,
    outline = NightTextQuiet, outlineVariant = NightLine, error = BrickNight, onError = Night0,
)

// Two voices. The phone's own serif, heavy, for the figure, the labels and the buttons, like the
// painted names on canal boats. The phone's own sans for everything that is read.
private val Painted = FontFamily.Serif
private val Letters = Typography(
    displayLarge = TextStyle(fontFamily = Painted, fontWeight = FontWeight.Bold, fontSize = 64.sp, lineHeight = 68.sp, fontFeatureSettings = "tnum, lnum"),
    headlineMedium = TextStyle(fontFamily = Painted, fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 32.sp),
    titleMedium = TextStyle(fontFamily = Painted, fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 26.sp),
    labelLarge = TextStyle(fontFamily = Painted, fontWeight = FontWeight.Bold, fontSize = 18.sp, lineHeight = 24.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, fontFeatureSettings = "tnum"),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, fontFeatureSettings = "tnum"),
)

// A knife leaves corners. Only the smallest rounding, everywhere.
private val Corners = Shapes(
    extraSmall = RoundedCornerShape(2.dp), small = RoundedCornerShape(2.dp), medium = RoundedCornerShape(4.dp),
    large = RoundedCornerShape(4.dp), extraLarge = RoundedCornerShape(4.dp),
)

@Composable
fun LockTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) Night else Day, typography = Letters, shapes = Corners, content = content)
}
