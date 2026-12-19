package com.saarlabs.tminus.android.util

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance

internal fun colorFromHex(hex: String): Color {
    val clean = hex.trim().removePrefix("#")
    val v = clean.toLong(16)
    return Color(0xFF000000L or v)
}

/** Keep the badge in MBTA colors, but adjust small countdown text for the actual row surface. */
internal fun readableRouteText(route: Color, background: Color, onSurface: Color): Color {
    val surface = background.luminance() + 0.05f
    for (step in 0..9) {
        val candidate = if (step == 0) route else lerp(route, onSurface, step / 10f)
        val ink = candidate.luminance() + 0.05f
        if (maxOf(ink, surface) / minOf(ink, surface) >= 4.5f) return candidate
    }
    return onSurface
}
