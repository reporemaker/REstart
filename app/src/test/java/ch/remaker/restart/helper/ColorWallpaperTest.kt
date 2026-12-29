package ch.remaker.restart.helper

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ColorWallpaperTest {

    private val black = 0xFF000000.toInt()
    private val white = 0xFFFFFFFF.toInt()

    @Test
    fun neverSetHereIsSet() {
        assertTrue(colorWallpaperNeeded(black, applied = null, appliedSystemId = 0, systemId = 7, appliedLockId = 0, lockId = 8))
    }

    @Test
    fun sameColourAndSameWallpaperIsLeftAlone() {
        // The case of every page start: nothing to do, the system is not asked to set anything
        assertFalse(colorWallpaperNeeded(black, applied = black, appliedSystemId = 7, systemId = 7, appliedLockId = 8, lockId = 8))
    }

    @Test
    fun anotherColourIsSet() {
        assertTrue(colorWallpaperNeeded(white, applied = black, appliedSystemId = 7, systemId = 7, appliedLockId = 8, lockId = 8))
    }

    @Test
    fun aWallpaperChangedElsewhereIsReplaced() {
        assertTrue(colorWallpaperNeeded(black, applied = black, appliedSystemId = 7, systemId = 9, appliedLockId = 8, lockId = 8))
        assertTrue(colorWallpaperNeeded(black, applied = black, appliedSystemId = 7, systemId = 7, appliedLockId = 8, lockId = 10))
    }

    @Test
    fun aPhoneWithoutWallpaperIdsIsJudgedByTheColourAlone() {
        // Ids of 0 or less: the wallpaper must not be set again at every page start
        assertFalse(colorWallpaperNeeded(black, applied = black, appliedSystemId = 0, systemId = -1, appliedLockId = 0, lockId = -1))
        assertTrue(colorWallpaperNeeded(white, applied = black, appliedSystemId = 0, systemId = -1, appliedLockId = 0, lockId = -1))
    }
}
