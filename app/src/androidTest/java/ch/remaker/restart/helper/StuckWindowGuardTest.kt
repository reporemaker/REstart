package ch.remaker.restart.helper

import android.os.SystemClock
import android.view.Display
import android.view.View
import android.view.ViewTreeObserver
import androidx.lifecycle.Lifecycle
import androidx.navigation.findNavController
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import ch.remaker.restart.MainActivity
import ch.remaker.restart.R
import ch.remaker.restart.data.Prefs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Makes Android believe the screen is off for the launcher's window, as seen on the phone, through
 * the framework's own field. Needs `adb shell settings put global hidden_api_policy 1`.
 */
class StuckWindowGuardTest {

    @Before
    fun skipOnboarding() {
        Prefs(InstrumentationRegistry.getInstrumentation().targetContext).setOnboardingCompleted(true)
    }

    private fun field(owner: Any, name: String) =
        generateSequence<Class<*>>(owner.javaClass) { it.superclass }
            .firstNotNullOf { c -> runCatching { c.getDeclaredField(name) }.getOrNull() }
            .apply { isAccessible = true }

    private fun attachInfo(view: View): Any = field(view, "mAttachInfo").get(view)!!

    private fun root(view: View): Any = attachInfo(view).let { field(it, "mViewRootImpl").get(it)!! }

    private fun believeScreenOff(view: View) = attachInfo(view).let { field(it, "mDisplayState").setInt(it, Display.STATE_OFF) }

    private fun draws(scenario: ActivityScenario<MainActivity>): Boolean {
        var seen = false
        val listener = ViewTreeObserver.OnDrawListener { seen = true }
        scenario.onActivity { it.window.decorView.apply { viewTreeObserver.addOnDrawListener(listener); invalidate() } }
        SystemClock.sleep(200)
        scenario.onActivity { it.window.decorView.viewTreeObserver.removeOnDrawListener(listener) }
        return seen
    }

    private fun stuckAfterResume(scenario: ActivityScenario<MainActivity>) {
        scenario.moveToState(Lifecycle.State.STARTED)
        scenario.moveToState(Lifecycle.State.RESUMED)
        scenario.onActivity { believeScreenOff(it.window.decorView) }
        assertFalse("the fault itself has to be there", draws(scenario))
    }

    @Test
    fun aHealthyWindowIsLeftAlone() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            SystemClock.sleep(1500)
            var before: Any? = null
            scenario.onActivity { before = root(it.window.decorView) }
            scenario.moveToState(Lifecycle.State.STARTED)
            scenario.moveToState(Lifecycle.State.RESUMED)
            SystemClock.sleep(1500)
            scenario.onActivity { assertSame(before, root(it.window.decorView)) }
        }
    }

    @Test
    fun aStuckWindowDrawsAgain() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            SystemClock.sleep(1500)
            var before: Any? = null
            scenario.onActivity { before = root(it.window.decorView) }
            stuckAfterResume(scenario)
            SystemClock.sleep(1500)
            assertTrue(draws(scenario))
            scenario.onActivity { assertNotSame(before, root(it.window.decorView)) }
        }
    }

    /** The drawer was opened while nothing was drawn: it shows, and the way back and in again works. */
    @Test
    fun aDrawerOpenedUnseenShows() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            SystemClock.sleep(1500)
            stuckAfterResume(scenario)
            val open = { scenario.onActivity { it.findNavController(R.id.nav_host_fragment).navigate(R.id.action_mainFragment_to_appListFragment) } }
            open()
            SystemClock.sleep(1500)
            assertTrue(draws(scenario))
            scenario.onActivity { assertEquals(1, shownPages(it)) }
            scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
            SystemClock.sleep(700)
            scenario.onActivity {
                assertEquals(R.id.mainFragment, it.findNavController(R.id.nav_host_fragment).currentDestination?.id)
                assertEquals(1, shownPages(it))
            }
            open()
            SystemClock.sleep(700)
            scenario.onActivity { assertEquals(1, shownPages(it)) }
        }
    }

    /** The drawing stops long after the return: the next touch brings it back. */
    @Test
    fun aTouchBringsTheWindowBack() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            SystemClock.sleep(2500)
            scenario.onActivity { believeScreenOff(it.window.decorView) }
            SystemClock.sleep(1500)
            assertFalse("nothing helps without a touch", draws(scenario))
            scenario.onActivity {
                val now = SystemClock.uptimeMillis()
                for (action in listOf(android.view.MotionEvent.ACTION_DOWN, android.view.MotionEvent.ACTION_CANCEL)) {
                    val event = android.view.MotionEvent.obtain(now, now, action, 500f, 1200f, 0)
                    it.dispatchTouchEvent(event)
                    event.recycle()
                }
            }
            SystemClock.sleep(1500)
            assertTrue(draws(scenario))
        }
    }

    /**
     * New windows are stuck too: the app has to restart itself, which ends this test run ("Process
     * crashed"). Only on request (-e restart true); whether it came back is seen from outside.
     */
    @Test
    fun aHopelessWindowRestartsTheApp() {
        org.junit.Assume.assumeTrue(InstrumentationRegistry.getArguments().getString("restart") == "true")
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            SystemClock.sleep(1500)
            scenario.moveToState(Lifecycle.State.STARTED)
            scenario.moveToState(Lifecycle.State.RESUMED)
            repeat(300) {
                scenario.onActivity { if (it.window.decorView.isAttachedToWindow) believeScreenOff(it.window.decorView) }
                SystemClock.sleep(10)
            }
        }
    }

    private fun shownPages(activity: MainActivity): Int {
        val host = activity.supportFragmentManager.findFragmentById(R.id.nav_host_fragment)!!
        return (host.view as android.view.ViewGroup).childCount
    }
}
