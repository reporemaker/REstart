package ch.remaker.restart.helper

import android.app.Activity
import android.os.Handler
import android.os.Looper
import android.view.Display
import android.view.View
import android.view.ViewTreeObserver
import ch.remaker.common.AppLogger
import ch.remaker.restart.helper.utils.AppReloader
import java.io.File

/**
 * Brings back a home screen that Android no longer draws.
 *
 * Android keeps, per window, whether the screen is on, and draws nothing while it believes it is
 * off. It learns of the change through an event. On a Galaxy S21 (Android 15) that event did not
 * reach the launcher after an unlock: one last frame stayed on the screen, touches still worked, so
 * the drawer opened unseen and shapes drawn on the "home screen" went to the drawer.
 *
 * After every return to the launcher, and after a touch, a frame is asked for. When none is drawn although the screen
 * is on, the window is taken down and put up again with the same views: a new window reads the state
 * of the screen afresh. (Activity.recreate() is no way out, it can keep the old window.)
 * Then it is checked again; if the new window is not drawn either, the app restarts itself, at most
 * once in [RESTART_PAUSE_MS], so a phone that draws nothing for another reason does not end in a loop.
 */
class StuckWindowGuard(private val activity: Activity) {

    private val handler = Handler(Looper.getMainLooper())
    private var frameSeen = false
    private var missed = 0
    private var checking = false
    private var resumed = false
    private var rebuilt = false
    private var observed: View? = null
    private val onDraw = ViewTreeObserver.OnDrawListener { frameSeen = true }

    /** Call from onResume. */
    fun start() {
        stop()
        resumed = true
        rebuilt = false
        begin()
    }

    /** Call when a finger goes down: the drawing may also stop later than right after the return. */
    fun touched() {
        if (resumed && !checking) begin()
    }

    private fun begin() {
        checking = true
        missed = 0
        handler.postDelayed(::ask, SETTLE_MS)
    }

    /** Call from onPause. */
    fun stop() {
        handler.removeCallbacksAndMessages(null)
        stopObserving()
        checking = false
        resumed = false
    }

    private fun ask() {
        val decor = activity.window.decorView
        if (!shouldDraw(decor)) {
            checking = false
            return
        }
        frameSeen = false
        observed = decor
        decor.viewTreeObserver.addOnDrawListener(onDraw)
        decor.invalidate()
        handler.postDelayed(::check, FRAME_MS)
    }

    private fun check() {
        val decor = observed ?: return
        stopObserving()
        if (frameSeen || !shouldDraw(decor)) {
            if (frameSeen && rebuilt) AppLogger.w(TAG, "Window is drawn again")
            rebuilt = false
            checking = false
            return
        }
        missed++
        // Asked twice: one missed frame may only be a busy moment
        when {
            missed < MISSES -> ask()
            !rebuilt -> {
                rebuilt = true
                rebuildWindow(decor)
                begin()
            }
            else -> restartApp()
        }
    }

    private fun stopObserving() {
        observed?.viewTreeObserver?.removeOnDrawListener(onDraw)
        observed = null
    }

    private fun shouldDraw(decor: View): Boolean =
        !activity.isFinishing && decor.isAttachedToWindow && decor.windowVisibility == View.VISIBLE &&
            decor.isShown && decor.display?.state == Display.STATE_ON

    private fun rebuildWindow(decor: View) {
        AppLogger.w(TAG, "Window not drawn although the screen is on: putting it up again")
        val params = decor.layoutParams
        try {
            activity.windowManager.removeViewImmediate(decor)
            activity.windowManager.addView(decor, params)
        } catch (e: RuntimeException) {
            // Without a window nothing can be shown: close, the system starts the home screen again
            AppLogger.w(TAG, "Window could not be put up again: $e")
            if (!decor.isAttachedToWindow) activity.finish()
        }
    }

    /** Stays in "checking" afterwards: nothing more is tried until the next return to the launcher. */
    private fun restartApp() {
        // A file and not a setting: it must not travel with a backup
        val mark = File(activity.noBackupFilesDir, "stuck_window_restart")
        if (!mayRestart(mark.lastModified(), System.currentTimeMillis())) {
            AppLogger.w(TAG, "Window still not drawn, the app was restarted a short while ago: left alone")
            return
        }
        try {
            mark.writeText("")
            mark.setLastModified(System.currentTimeMillis())
        } catch (e: java.io.IOException) {
            AppLogger.w(TAG, "Restart could not be noted, so it is not done: $e")
            return
        }
        AppLogger.w(TAG, "Window still not drawn: restarting the app")
        AppReloader.restartApp(activity)
    }

    private companion object {
        const val TAG = "StuckWindowGuard"
        const val SETTLE_MS = 300L
        const val FRAME_MS = 250L
        const val MISSES = 2
    }
}

internal const val RESTART_PAUSE_MS = 10 * 60 * 1000L

/** [last] is 0 when the app never restarted itself; a time in the future means the clock was set back. */
internal fun mayRestart(last: Long, now: Long): Boolean = last > now || now - last >= RESTART_PAUSE_MS
