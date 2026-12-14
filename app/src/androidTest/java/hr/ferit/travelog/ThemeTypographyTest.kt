package hr.ferit.travelog

import android.graphics.Typeface
import android.text.TextPaint
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontSynthesis
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.createFontFamilyResolver
import androidx.core.content.res.ResourcesCompat
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import hr.ferit.travelog.ui.theme.AppTypography
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ThemeTypographyTest {
    @Test
    fun materialStylesResolveBundledFonts() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val resolver = createFontFamilyResolver(context)

        fun assertFont(style: TextStyle, fontRes: Int) {
            val expected = checkNotNull(ResourcesCompat.getFont(context, fontRes))
            val actual = resolver.resolve(
                fontFamily = style.fontFamily,
                fontWeight = style.fontWeight ?: FontWeight.Normal,
                fontStyle = style.fontStyle ?: FontStyle.Normal,
                fontSynthesis = style.fontSynthesis ?: FontSynthesis.All,
            ).value as Typeface
            val paint = TextPaint().apply { textSize = 64f }
            val sample = "TraveLog: čćđšž 0123456789"
            paint.typeface = expected
            val expectedWidth = paint.measureText(sample)
            paint.typeface = actual
            assertEquals(expectedWidth, paint.measureText(sample), 0.01f)
        }

        assertFont(AppTypography.bodyLarge, R.font.figtree_regular)
        assertFont(AppTypography.labelLarge, R.font.figtree_medium)
        assertFont(AppTypography.headlineLarge, R.font.young_serif_regular)
    }
}
