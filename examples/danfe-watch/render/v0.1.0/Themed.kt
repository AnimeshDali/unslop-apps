// The theme version 0.1.0 shipped with, copied from its MainActivity.
package com.animeshdali.appbudget

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

@Composable
fun Themed(content: @Composable () -> Unit) = MaterialTheme(colorScheme = darkColorScheme(), content = content)
