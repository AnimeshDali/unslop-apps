// The app's own theme at version 0.3.0, in dark.
package com.animeshdali.appbudget

import androidx.compose.runtime.Composable
import com.animeshdali.appbudget.ui.theme.AppBudgetTheme

@Composable
fun Themed(content: @Composable () -> Unit) = AppBudgetTheme(darkTheme = true, content = content)
