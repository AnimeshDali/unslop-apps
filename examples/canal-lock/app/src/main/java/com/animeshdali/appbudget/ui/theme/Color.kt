// The inks. Bottle green, brick and ochre on paper, as a three-color linocut would have them.
// Input  is nothing; these are the fixed values the app is drawn from.
// Output is a set of colors used by Theme.kt, by the lock and by the buttons.
// ContrastTest measures every pair of text and surface, in light and in dark.
package com.animeshdali.appbudget.ui.theme

import androidx.compose.ui.graphics.Color

// Paper by day, in steps from the page outward.
internal val Paper0 = Color(0xFFFBF5E8)
internal val Paper1 = Color(0xFFF4EBD9)
internal val Paper2 = Color(0xFFEDE2CB)
internal val Paper3 = Color(0xFFE5D8BD)
internal val PaperLine = Color(0xFFCDBF9F)
internal val PaperText = Color(0xFF1B2B23)
internal val PaperTextQuiet = Color(0xFF4A5A4F)

// The same paper at night, with a little of the green left in it.
internal val Night0 = Color(0xFF0E1511)
internal val Night1 = Color(0xFF131C17)
internal val Night2 = Color(0xFF1B2721)
internal val Night3 = Color(0xFF24332B)
internal val NightLine = Color(0xFF3A4D42)
internal val NightText = Color(0xFFEDE4D0)
internal val NightTextQuiet = Color(0xFFAAB7A9)

// The three inks, and the dark one that lines are cut from.
internal val Green = Color(0xFF1F4B3A)
internal val GreenNight = Color(0xFF9CC2A6)
internal val Brick = Color(0xFFA83A26)
internal val BrickNight = Color(0xFFEFA08E)
internal val Ochre = Color(0xFFE0A526)
internal val Leaf = Color(0xFF8FA98A)
internal val InkDark = Color(0xFF1B2B23)
internal val Cut = Color(0xFFF4EBD9)
