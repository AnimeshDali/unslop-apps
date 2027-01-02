// Checks that the lock says what the app knows, and that every state looks different from the others.
package com.animeshdali.appbudget

import com.animeshdali.appbudget.ui.lock.LockPose
import com.animeshdali.appbudget.ui.lock.lockPose
import com.animeshdali.appbudget.usage.BlockDecision
import com.animeshdali.appbudget.usage.BlockReason
import com.animeshdali.appbudget.usage.BudgetSettings
import com.animeshdali.appbudget.usage.BudgetStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

private const val MINUTE = 60_000L

class LockPoseTest {

    private fun status(day: Long?, week: Long? = null, inside: Boolean = true, full: Long = 30 * MINUTE) = BudgetStatus(
        settings = BudgetSettings(dailyBudgetMillis = if (day == null) -1L else full, weeklyBudgetMillis = if (week == null) -1L else 180 * MINUTE),
        todayUsedMillis = 0L,
        weekUsedMillis = 0L,
        daysWithNoRecord = emptyList(),
        currentPackage = null,
        decision = BlockDecision(day == 0L, BlockReason.WITHIN_BUDGET, day, week),
        insideWindow = inside,
    )

    @Test
    fun `the water is the share of the time that is left`() {
        assertEquals(1f, lockPose(status(30 * MINUTE), true, false).level)
        assertEquals(0.5f, lockPose(status(15 * MINUTE), true, false).level)
        assertEquals(0f, lockPose(status(0L), true, false).level)
    }

    @Test
    fun `the tighter limit decides`() {
        val pose = lockPose(status(day = 20 * MINUTE, week = 18 * MINUTE), true, false)
        assertEquals(0.1f, pose.level)
        assertEquals(180, pose.full)
    }

    @Test
    fun `the lamps are out when nothing is left and outside the hours`() {
        assertTrue(lockPose(status(1 * MINUTE), true, false).awake)
        assertFalse(lockPose(status(0L), true, false).awake)
        val waiting = lockPose(status(30 * MINUTE, inside = false), true, false)
        assertFalse(waiting.awake)
        assertEquals(1f, waiting.level)
    }

    @Test
    fun `limits that are off are an open lock with no boat`() {
        for (pose in listOf(lockPose(status(30 * MINUTE), false, false), lockPose(null, true, false))) {
            assertFalse(pose.gates)
            assertFalse(pose.boat)
        }
    }

    @Test
    fun `a limit of nothing and no limit at all need no board`() {
        assertNull(lockPose(status(0L, full = 0L), true, false).full)
        assertNull(lockPose(status(null), true, false).full)
        assertEquals(1f, lockPose(status(null), true, false).level)
    }

    @Test
    fun `no two states look the same`() {
        val states: List<LockPose> = listOf(
            lockPose(status(30 * MINUTE), true, false),
            lockPose(status(12 * MINUTE), true, false),
            lockPose(status(0L), true, false),
            lockPose(status(30 * MINUTE, inside = false), true, false),
            lockPose(status(30 * MINUTE), false, false),
            lockPose(status(30 * MINUTE), true, true),
        )
        assertEquals(states.size, states.toSet().size)
    }
}
