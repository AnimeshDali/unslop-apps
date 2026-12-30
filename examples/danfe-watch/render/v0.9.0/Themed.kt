// The app's own theme at version 0.9.0, in dark.
package com.animeshdali.appbudget

import androidx.compose.runtime.Composable
import com.animeshdali.appbudget.ui.theme.DanfeWatchTheme

@Composable
fun Themed(content: @Composable () -> Unit) = DanfeWatchTheme(darkTheme = true, content = content)
