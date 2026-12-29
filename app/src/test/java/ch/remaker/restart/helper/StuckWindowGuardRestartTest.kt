package ch.remaker.restart.helper

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StuckWindowGuardRestartTest {

    private val now = 1_800_000_000_000L

    @Test
    fun theFirstRestartIsAllowed() = assertTrue(mayRestart(0, now))

    @Test
    fun aSecondOneSoonAfterIsNot() = assertFalse(mayRestart(now - RESTART_PAUSE_MS + 1, now))

    @Test
    fun afterThePauseItIsAllowedAgain() = assertTrue(mayRestart(now - RESTART_PAUSE_MS, now))

    @Test
    fun aClockSetBackDoesNotBlockIt() = assertTrue(mayRestart(now + 1, now))
}
