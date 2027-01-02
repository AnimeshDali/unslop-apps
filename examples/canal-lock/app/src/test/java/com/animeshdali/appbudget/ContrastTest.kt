// Measures every pair of text and surface the page uses, by day and by night.
package com.animeshdali.appbudget

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.animeshdali.appbudget.ui.theme.*
import org.junit.Assert.assertTrue
import org.junit.Test

class ContrastTest {

    private fun ratio(a: Color, b: Color): Float {
        val (dark, light) = listOf(a.luminance(), b.luminance()).sorted()
        return (light + 0.05f) / (dark + 0.05f)
    }

    private fun reaches(least: Float, vararg pairs: Triple<String, Color, Color>) =
        pairs.forEach { (name, a, b) -> assertTrue("$name is ${ratio(a, b)}", ratio(a, b) >= least) }

    @Test
    fun `text by day`() = reaches(
        4.5f,
        Triple("text on the page", PaperText, Paper1), Triple("text on the save bar", PaperText, Paper2),
        Triple("quiet text on the page", PaperTextQuiet, Paper1), Triple("quiet text on the save bar", PaperTextQuiet, Paper2),
        Triple("a refusal", Brick, Paper2), Triple("a link", Green, Paper2),
    )

    @Test
    fun `text by night`() = reaches(
        4.5f,
        Triple("text on the page", NightText, Night1), Triple("text on the save bar", NightText, Night2),
        Triple("quiet text on the page", NightTextQuiet, Night1), Triple("quiet text on the save bar", NightTextQuiet, Night2),
        Triple("a refusal", BrickNight, Night2), Triple("a link", GreenNight, Night2),
    )

    @Test
    fun `what is written on the buttons`() = reaches(4.5f, Triple("brick", Cut, Brick), Triple("green", Cut, Green))

    @Test
    fun `controls stand out from the page`() = reaches(
        3f,
        Triple("the float by day", InkDark, Paper1), Triple("the water by day", Green, Paper3),
        Triple("the float by night", Ochre, Night1),
    )
}
