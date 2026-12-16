package com.zomato.sushi.compose.markdown

import androidx.compose.runtime.AbstractApplier
import androidx.compose.runtime.Composition
import androidx.compose.runtime.Recomposer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.isSpecified
import com.zomato.sushi.compose.foundation.SushiTextSize100
import com.zomato.sushi.compose.foundation.SushiTextSize300
import com.zomato.sushi.compose.foundation.SushiTextSize500
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Tests for [MarkdownParser.default], covering `<u>` underline tags next to font weight
 * tags and links (the case where [FontWeightProcessor] used to swallow the text between two
 * `<u>` links) and the existing bold, italic, strikethrough, colour, font weight and link
 * behaviours.
 */
class MarkdownParserTest {

    /** A single `<u>` pair is stripped and its text gets the underline annotation. */
    @Test
    fun singleUnderline() {
        val result = parse("normal<u>underlined<u>normal")

        assertEquals("normalunderlinednormal", result.text)
        assertEquals(listOf(6 to 16), result.underlineRanges())
    }

    /** Two `<u>` pairs on one line stay separate and keep the text between them. */
    @Test
    fun twoUnderlines() {
        val result = parse("<u>first<u> and <u>second<u>")

        assertEquals("first and second", result.text)
        assertEquals(listOf(0 to 5, 10 to 16), result.underlineRanges())
    }

    /** The consent text of da65b7e2: two coloured `<u>` links joined by " and ". */
    @Test
    fun twoUnderlinedColouredLinksKeepTextBetweenThem() {
        val result = parse(
            "I agree to the [{color.text.brand|<u>T&C<u>}](https://example.com/tnc) and " +
                "[{color.text.brand|<u>Privacy Policy<u>}](https://example.com/privacy)"
        )

        assertEquals("I agree to the T&C and Privacy Policy", result.text)
        assertEquals(listOf(15 to 18, 23 to 37), result.underlineRanges())
        assertEquals(
            listOf("https://example.com/tnc", "https://example.com/privacy"),
            result.linkUrls()
        )
        assertTrue(result.fontSizes().isEmpty(), "no font size span expected: ${result.fontSizes()}")
    }

    /** A `<u>` pair nested inside a font weight tag is styled by both processors. */
    @Test
    fun underlineNestedInFontWeight() {
        val result = parse("a<bold-300|<u>Bold<u>>b")

        assertEquals("aBoldb", result.text)
        assertEquals(listOf(1 to 5), result.underlineRanges())
        assertEquals(listOf(Triple(1, 5, FontWeight.Bold)), result.fontWeights())
        assertEquals(listOf(SushiTextSize300), result.fontSizes())
    }

    /** A font weight tag nested inside a `<u>` pair is styled by both processors. */
    @Test
    fun fontWeightNestedInUnderline() {
        val result = parse("<u>x<semibold-100|y>z<u>")

        assertEquals("xyz", result.text)
        assertEquals(listOf(0 to 3), result.underlineRanges())
        assertEquals(listOf(Triple(1, 2, FontWeight.SemiBold)), result.fontWeights())
        assertEquals(listOf(SushiTextSize100), result.fontSizes())
    }

    /** `**bold**` keeps working. */
    @Test
    fun bold() {
        val result = parse("normal**bold**normal")

        assertEquals("normalboldnormal", result.text)
        assertEquals(listOf(Triple(6, 10, FontWeight.Bold)), result.fontWeights())
    }

    /** Bold inside an underlined link keeps working. */
    @Test
    fun boldUnderlinedLink() {
        val result = parse("[**<u>Go<u>**](https://example.com)")

        assertEquals("Go", result.text)
        assertEquals(listOf(0 to 2), result.underlineRanges())
        assertEquals(listOf(Triple(0, 2, FontWeight.Bold)), result.fontWeights())
        assertEquals(listOf("https://example.com"), result.linkUrls())
    }

    /** A font weight tag with weight and size keeps working, including multi-line text. */
    @Test
    fun fontWeightWithSize() {
        val result = parse("a<semibold-300|b\nc>d")

        assertEquals("ab\ncd", result.text)
        assertEquals(listOf(Triple(1, 4, FontWeight.SemiBold)), result.fontWeights())
        assertEquals(listOf(SushiTextSize300), result.fontSizes())
    }

    /** An unknown weight and size fall back to regular weight and size 500, as before. */
    @Test
    fun fontWeightFallbacks() {
        val result = parse("<unknown|x>")

        assertEquals("x", result.text)
        assertEquals(listOf(Triple(0, 1, FontWeight.Normal)), result.fontWeights())
        assertEquals(listOf(SushiTextSize500), result.fontSizes())
    }

    /** Two font weight tags on one line stay separate. */
    @Test
    fun twoFontWeights() {
        val result = parse("<bold-100|a> and <medium-300|b>")

        assertEquals("a and b", result.text)
        assertEquals(
            listOf(Triple(0, 1, FontWeight.Bold), Triple(6, 7, FontWeight.Medium)),
            result.fontWeights()
        )
    }

    /** Links become URL annotations when clickable and stay raw text when not. */
    @Test
    fun links() {
        val clickable = parse("go to [Google](https://google.com) now")
        assertEquals("go to Google now", clickable.text)
        assertEquals(listOf("https://google.com"), clickable.linkUrls())

        val notClickable = parse(
            "[Google](https://google.com)",
            MarkdownParserProps.default.copy(isClickable = false)
        )
        assertEquals("[Google](https://google.com)", notClickable.text)
        assertTrue(notClickable.linkUrls().isEmpty())
    }

    /** The first sample of the parser preview: every processor in one string. */
    @Test
    fun previewSample() {
        val result = parse(
            "normal_italic_<bold-100|{red-500|smallBoldRed}smallBold>normal**bold**normal" +
                "~~cutthrough~~[<bold-800|{red-500|Go}>ooo**ooo**gle](https://google.com)"
        )

        assertEquals(
            "normalitalicsmallBoldRedsmallBoldnormalboldnormalcutthroughGooooooogle",
            result.text
        )
        assertEquals(listOf("https://google.com"), result.linkUrls())
        assertEquals(2, result.spanStyles.count { it.item.color != Color.Unspecified })
    }

    /** Text with no markdown is returned as is. */
    @Test
    fun plainText() {
        assertEquals("plain", parse("plain").text)
        assertEquals("a < b and c > d", parse("a < b and c > d").text)
    }

    /** Runs [MarkdownParser.default] inside a composition and returns its result. */
    private fun parse(
        text: String,
        props: MarkdownParserProps = MarkdownParserProps.default
    ): AnnotatedString {
        var result: AnnotatedString? = null
        val recomposer = Recomposer(EmptyCoroutineContext)
        val composition = Composition(NoOpApplier, recomposer)
        try {
            // The first composition runs synchronously, so no frame clock is needed.
            composition.setContent { result = MarkdownParser.default.parse(text, props) }
        } finally {
            composition.dispose()
            recomposer.cancel()
        }
        return checkNotNull(result)
    }

    /** Applier for a composition that emits no nodes; the parser only computes a value. */
    private object NoOpApplier : AbstractApplier<Unit>(Unit) {
        override fun insertTopDown(index: Int, instance: Unit) = Unit
        override fun insertBottomUp(index: Int, instance: Unit) = Unit
        override fun remove(index: Int, count: Int) = Unit
        override fun move(from: Int, to: Int, count: Int) = Unit
        override fun onClear() = Unit
    }

    /** Ranges carrying the [UnderlineAnnotaterProcessor] annotation. */
    private fun AnnotatedString.underlineRanges(): List<Pair<Int, Int>> =
        getStringAnnotations(UnderlineAnnotaterProcessor.ANNOTATION_TAG, 0, length)
            .map { it.start to it.end }

    /**
     * Distinct URLs of the link annotations, in text order. Later processors rebuild the
     * string piece by piece, so one link can end up as several adjacent annotations.
     */
    private fun AnnotatedString.linkUrls(): List<String> =
        getLinkAnnotations(0, length).mapNotNull { (it.item as? LinkAnnotation.Url)?.url }.distinct()

    /**
     * Non-empty span styles that set a font weight, as (start, end, weight). Empty spans are
     * skipped: rebuilding a string around a removed tag can leave a zero-length copy behind.
     */
    private fun AnnotatedString.fontWeights(): List<Triple<Int, Int, FontWeight>> =
        spanStyles
            .filter { it.start < it.end }
            .mapNotNull { range -> range.item.fontWeight?.let { Triple(range.start, range.end, it) } }

    /** Font sizes set by span styles. */
    private fun AnnotatedString.fontSizes() =
        spanStyles.map { it.item.fontSize }.filter { it.isSpecified }
}
