// The app's only screen: permissions, the limits, and the lock.
// Input  is the stored settings.
// Output is saved settings and a started or stopped service.
// Every save goes through SettingsGuard, so the lock is enforced here as well as described.
package com.animeshdali.appbudget

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.animeshdali.appbudget.data.Prefs
import com.animeshdali.appbudget.service.BlockOverlay
import com.animeshdali.appbudget.service.BudgetService
import com.animeshdali.appbudget.ui.BudgetScreen
import com.animeshdali.appbudget.ui.theme.LockTheme
import com.animeshdali.appbudget.usage.UsageEventReader

class MainActivity : ComponentActivity() {

    private lateinit var prefs: Prefs

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        prefs = Prefs(this)

        setContent {
            LockTheme {
                BudgetScreen(
                    prefs = prefs,
                    hasUsageAccess = { UsageEventReader.hasUsageAccess(this) },
                    hasOverlayPermission = { BlockOverlay.hasOverlayPermission(this) },
                    onOpenUsageAccessSettings = { openUsageAccessSettings() },
                    onOpenOverlaySettings = { openOverlaySettings() },
                    onOpenBatterySettings = { openBatterySettings() },
                    onStartService = { BudgetService.start(this) },
                    onStopService = { BudgetService.stop(this) },
                )
            }
        }
    }

    // Function that opens the Settings page where usage access is granted. There is no
    // runtime dialog for this permission, so the user has to be sent there.
    private fun openUsageAccessSettings() {
        startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS))
    }

    // Function that opens the Settings page where drawing over other apps is granted.
    private fun openOverlaySettings() {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:$packageName"),
        )
        startActivity(intent)
    }

    // Function that opens the battery settings, so the user can stop Android from killing
    // the service. On several makes of phone the service will not survive without this.
    private fun openBatterySettings() {
        val intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
        } else {
            Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:$packageName"))
        }
        startActivity(intent)
    }
}
