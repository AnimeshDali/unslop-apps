// What the canal lock shows, decided from what the app knows and nothing else.
// Input  is the budget's status, whether the limits are on, and whether the settings are locked.
// Output is a LockPose for LockScene to draw.
//
// Plain Kotlin with no Android in it, so that every state is unit tested.
package com.animeshdali.appbudget.ui.lock

import com.animeshdali.appbudget.usage.BudgetStatus
import java.util.concurrent.TimeUnit

// How the lock stands at one moment.
// level is the water, 1 full and 0 empty. It is the share of the time that is left.
// awake is whether somebody is aboard: lamps in the windows and smoke from the chimney.
// gates is whether they are shut. They stand open only when the limits are switched off.
// boat is whether there is one. An open lock with no boat is the picture of limits that are off.
// chained is whether the beam is chained, because the settings are locked.
// full is the minutes the top mark of the board stands for, or null where no limit is set.
data class LockPose(
    val level: Float = 1f,
    val awake: Boolean = true,
    val gates: Boolean = true,
    val boat: Boolean = true,
    val chained: Boolean = false,
    val full: Int? = 30,
)

// What is left, the tighter of the two limits, and which one it is.
data class Left(val millis: Long, val ofMillis: Long, val weekly: Boolean)

// Function that finds the limit that will run out first.
// Returns null where there is none.
fun leftNow(status: BudgetStatus): Left? {
    val day = status.decision.dailyRemainingMillis?.let { Left(it, status.settings.dailyBudgetMillis, false) }
    val week = status.decision.weeklyRemainingMillis?.let { Left(it, status.settings.weeklyBudgetMillis, true) }
    return listOfNotNull(day, week).minByOrNull { it.millis }
}

fun lockPose(status: BudgetStatus?, on: Boolean, chained: Boolean): LockPose {
    // Step 1: Off, or nothing to go by. The gates stand open and nobody waits.
    if (!on || status == null) return LockPose(0f, awake = false, gates = false, boat = false, chained = chained, full = null)

    // Step 2: Outside the hours. The boat is moored at the top with its lamps out.
    val left = leftNow(status)
    val full = left?.let { TimeUnit.MILLISECONDS.toMinutes(it.ofMillis).toInt() }?.takeIf { it > 0 }
    if (!status.insideWindow) return LockPose(1f, awake = false, chained = chained, full = full)

    // Step 3: Inside them. The water is what is left.
    val share = if (left == null) 1f else (left.millis.toFloat() / left.ofMillis.coerceAtLeast(1L)).coerceIn(0f, 1f)
    return LockPose(share, awake = share > 0f, chained = chained, full = full)
}
