package com.ivy.design.system.colors

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
object IvyColors {
    val White = Color(0xFFF6F8F3)
    val ExtraLightGray = Color(0xFFE6ECE2)
    val LightGray = Color(0xFFC4CCC8)
    val Gray = Color(0xFF7B8793)
    val DarkGray = Color(0xFF242C34)
    val ExtraDarkGray = Color(0xFF192028)
    val Black = Color(0xFF0F1318)
    val TrueBlack = Color(0xFF000000)

    val Red = ColorShades(
        extraLight = Color(0xFFFFD3CE),
        light = Color(0xFFFFB4AB),
        kindaLight = Color(0xFFFF8F84),
        primary = Color(0xFFFF6F61),
        kindaDark = Color(0xFFD9594D),
        dark = Color(0xFF8F342C),
        extraDark = Color(0xFF52201C),
    )
    val Orange = ColorShades(
        extraLight = Color(0xFFFFE4B0),
        light = Color(0xFFFFD584),
        kindaLight = Color(0xFFFFC862),
        primary = Color(0xFFFFB547),
        kindaDark = Color(0xFFD99A39),
        dark = Color(0xFF8F6420),
        extraDark = Color(0xFF523914),
    )
    val Yellow = ColorShades(
        extraLight = Color(0xFFF5E9AB),
        light = Color(0xFFF5E287),
        kindaLight = Color(0xFFF5DC62),
        primary = Color(0xFFF5D018),
        kindaDark = Color(0xFFCCAD14),
        dark = Color(0xFFA38B10),
        extraDark = Color(0xFF7A680C),
    )
    val Green = ColorShades(
        extraLight = Color(0xFFBDF3DA),
        light = Color(0xFF8EEBC1),
        kindaLight = Color(0xFF65E3A8),
        primary = Color(0xFF3DDC97),
        kindaDark = Color(0xFF31B97E),
        dark = Color(0xFF1F7A55),
        extraDark = Color(0xFF14493A),
    )
    val Blue = ColorShades(
        extraLight = Color(0xFFD5DEFF),
        light = Color(0xFFB4C4FF),
        kindaLight = Color(0xFF8FA8FF),
        primary = Color(0xFF6B8CFF),
        kindaDark = Color(0xFF5674D9),
        dark = Color(0xFF34479B),
        extraDark = Color(0xFF1D2759),
    )
    val Purple = ColorShades(
        extraLight = Color(0xFFF1FBC4),
        light = Color(0xFFE7FAA8),
        kindaLight = Color(0xFFD9F66E),
        primary = Color(0xFFC6F135),
        kindaDark = Color(0xFFA6CC2B),
        dark = Color(0xFF6F8F10),
        extraDark = Color(0xFF3A4A08),
    )
    val Violet = ColorShades(
        extraLight = Color(0xFFE0D6FF),
        light = Color(0xFFC9B9FF),
        kindaLight = Color(0xFFB39CFF),
        primary = Color(0xFF9D7BFF),
        kindaDark = Color(0xFF8264D9),
        dark = Color(0xFF51409F),
        extraDark = Color(0xFF2C2358),
    )
    val Pink = ColorShades(
        extraLight = Color(0xFFF5ABD0),
        light = Color(0xFFF587BE),
        kindaLight = Color(0xFFF562AB),
        primary = Color(0xFFF53D99),
        kindaDark = Color(0xFFCC3380),
        dark = Color(0xFF8F2459),
        extraDark = Color(0xFF521433),
    )
}
