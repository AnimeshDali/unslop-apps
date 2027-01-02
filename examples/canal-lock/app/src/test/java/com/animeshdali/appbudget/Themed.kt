// The app's own theme, by day or by night, whichever the test asks the phone for.
package com.animeshdali.appbudget

import androidx.compose.runtime.Composable
import com.animeshdali.appbudget.ui.theme.LockTheme

@Composable
fun Themed(content: @Composable () -> Unit) = LockTheme(content = content)
