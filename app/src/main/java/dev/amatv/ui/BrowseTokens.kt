package dev.amatv.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Canvas scaling for the browse shell.
 *
 * On a 16:9 panel this is identical to the shipped area formula, so Android TV
 * renders exactly as before. Anything that is not 16:9 — a 1920x720 head unit,
 * a 1024x600 dash display, a tablet in portrait — used to get a canvas shorter
 * or wider than 960x540, which put cards and controls outside the panel; on a
 * touch-only screen that means they cannot be reached at all. Fitting both axes
 * keeps every target inside the visible area.
 */
@Composable
internal fun TvBrowseViewport(content: @Composable () -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val width = constraints.maxWidth.toFloat()
        val height = constraints.maxHeight.toFloat()
        val scale = if (width <= 0f || height <= 0f) 1f
            else minOf(width / DesignWidthDp, height / DesignHeightDp).coerceIn(0.4f, 4f)
        CompositionLocalProvider(LocalDensity provides Density(scale, LocalDensity.current.fontScale)) {
            content()
        }
    }
}

private const val DesignWidthDp = 960f
private const val DesignHeightDp = 540f

/** Apple Music television photo proportions on a 960dp-wide canvas. */
internal object BrowseTokens {
    val Background = Color(0xFF536172)
    val Surface = Color(0xFF464B5A)
    val SafeHorizontal = 40.dp
    val SafeTop = 30.dp
    // Keep the first content line clear of the 29.5dp + 30dp navigation pill.
    val ContentTop = 78.dp
    val ColumnGap = 18.dp
    val ShelfGap = 14.dp
    val HeadingSize = 18.sp
    val HeadingLineHeight = 23.sp
    val HeadingCardGap = 8.dp
    val RowHorizontalPadding = 14.dp
    val RowVerticalPadding = 20.dp

    val ShowcaseWidth = 200.dp
    val ShowcaseHeight = 278.dp
    val ShowcaseRadius = 10.dp
    val CardWidth = 124.dp
    val CardHeight = 170.dp
    val CardRadius = 6.dp

    const val ShowcaseFocusScale = 1.035f
    const val CardFocusScale = 1.04f
}
