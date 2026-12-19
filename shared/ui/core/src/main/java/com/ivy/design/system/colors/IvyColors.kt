package com.ivy.design.system.colors

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
object IvyColors {
    val White = Color(0xFFF5F7FF)
    val ExtraLightGray = Color(0xFFE7ECFA)
    val LightGray = Color(0xFFC3CBDC)
    val Gray = Color(0xFF7B869E)
    val DarkGray = Color(0xFF1A2236)
    val ExtraDarkGray = Color(0xFF0F1626)
    val Black = Color(0xFF070A12)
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
        extraLight = Color(0xFFE0F4FE),
        light = Color(0xFFBAE6FD),
        kindaLight = Color(0xFF7DD3FC),
        primary = Color(0xFF38BDF8),
        kindaDark = Color(0xFF1FA3E0),
        dark = Color(0xFF0C6FA6),
        extraDark = Color(0xFF0C4A6E),
    )
    val Purple = ColorShades(
        extraLight = Color(0xFFE3EAFF),
        light = Color(0xFFC9D6FF),
        kindaLight = Color(0xFF9DB6FF),
        primary = Color(0xFF3D6BFF),
        kindaDark = Color(0xFF2F55D6),
        dark = Color(0xFF1E3FA8),
        extraDark = Color(0xFF10256A),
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
