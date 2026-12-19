package io.github.treesoftware.compose.ui.foundations

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.text.TextStyle

val LocalTextStyle: ProvidableCompositionLocal<TextStyle> =
    compositionLocalOf { Typography().body }
