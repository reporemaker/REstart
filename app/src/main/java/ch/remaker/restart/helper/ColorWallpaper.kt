package ch.remaker.restart.helper

import android.app.WallpaperManager
import android.content.Context
import androidx.core.content.edit
import androidx.core.graphics.createBitmap
import ch.remaker.common.AppLogger
import ch.remaker.restart.data.FORCED_WALLPAPER_COLOR
import ch.remaker.restart.data.FORCED_WALLPAPER_LOCK_ID
import ch.remaker.restart.data.FORCED_WALLPAPER_SYSTEM_ID
import ch.remaker.restart.data.Prefs
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean

/**
 * "Replace the wallpaper with the background colour".
 *
 * Setting a wallpaper is synchronous: Android compresses the picture, hands it to the system and
 * waits until the system has taken it, for up to 30 seconds. This used to happen on the main thread
 * at every page start (each return to the home screen, each opening and closing of the drawer), twice
 * (home and lock screen): the home screen froze while the system worked, swipes made meanwhile were
 * lost, and the system rebuilt its wallpaper hundreds of times a day.
 *
 * Now the wallpaper is set on a thread of its own and only when it is not there yet: never set here,
 * another background colour, or a wallpaper changed since by someone else. Every page start still
 * checks, off the main thread, which costs nothing when nothing changed.
 */
object ColorWallpaper {

    private val worker = Executors.newSingleThreadExecutor { Thread(it, "ColorWallpaper").apply { isDaemon = true } }

    /** A check is waiting or running; a page start meanwhile adds nothing (the next one checks again). */
    private val busy = AtomicBoolean(false)

    /** Checks off the main thread and sets the wallpaper when it is not the background colour yet. */
    fun ensure(context: Context) {
        val app = context.applicationContext
        if (!busy.compareAndSet(false, true)) return
        worker.execute {
            try {
                applyIfNeeded(app)
            } catch (e: Exception) {
                AppLogger.e("ColorWallpaper", "Could not set the colour wallpaper", e)
            } finally {
                busy.set(false)
            }
        }
    }

    /** Forgets what was set here, so the next [ensure] sets the wallpaper again (the switch was turned). */
    fun forget(prefs: Prefs) {
        prefs.prefsNormal.edit {
            remove(FORCED_WALLPAPER_COLOR)
            remove(FORCED_WALLPAPER_SYSTEM_ID)
            remove(FORCED_WALLPAPER_LOCK_ID)
        }
    }

    private fun applyIfNeeded(context: Context) {
        val prefs = Prefs(context)
        if (!prefs.forceWallpaper) return
        val manager = WallpaperManager.getInstance(context)
        if (!manager.isWallpaperSupported || !manager.isSetWallpaperAllowed) return

        val color = prefs.backgroundColor
        val stored = prefs.prefsNormal
        val applied = if (stored.contains(FORCED_WALLPAPER_COLOR)) stored.getInt(FORCED_WALLPAPER_COLOR, 0) else null
        val needed = colorWallpaperNeeded(
            color, applied,
            appliedSystemId = stored.getInt(FORCED_WALLPAPER_SYSTEM_ID, 0),
            systemId = manager.getWallpaperId(WallpaperManager.FLAG_SYSTEM),
            appliedLockId = stored.getInt(FORCED_WALLPAPER_LOCK_ID, 0),
            lockId = manager.getWallpaperId(WallpaperManager.FLAG_LOCK),
        )
        if (!needed) return

        // The size the system asks for; some phones report none, then the screen's
        val metrics = context.resources.displayMetrics
        val width = manager.desiredMinimumWidth.takeIf { it > 0 } ?: metrics.widthPixels.coerceAtLeast(1)
        val height = manager.desiredMinimumHeight.takeIf { it > 0 } ?: metrics.heightPixels.coerceAtLeast(1)
        val bitmap = createBitmap(width, height).apply { eraseColor(color) }
        val systemId = manager.setBitmap(bitmap, null, true, WallpaperManager.FLAG_SYSTEM)
        val lockId = manager.setBitmap(bitmap, null, true, WallpaperManager.FLAG_LOCK)
        bitmap.recycle()

        stored.edit {
            putInt(FORCED_WALLPAPER_COLOR, color)
            putInt(FORCED_WALLPAPER_SYSTEM_ID, systemId)
            putInt(FORCED_WALLPAPER_LOCK_ID, lockId)
        }
        AppLogger.i("ColorWallpaper", "Wallpaper set to the background colour")
    }
}

/**
 * Whether the colour wallpaper has to be set: never set here ([applied] null), another colour since,
 * or a wallpaper changed since (Android gives each wallpaper a new id). A phone that reports no ids
 * (0 or less) is judged by the colour alone, or the wallpaper would be set again at every page start.
 */
internal fun colorWallpaperNeeded(
    color: Int,
    applied: Int?,
    appliedSystemId: Int,
    systemId: Int,
    appliedLockId: Int,
    lockId: Int,
): Boolean {
    if (applied == null || applied != color) return true
    if (appliedSystemId > 0 && systemId != appliedSystemId) return true
    if (appliedLockId > 0 && lockId != appliedLockId) return true
    return false
}
