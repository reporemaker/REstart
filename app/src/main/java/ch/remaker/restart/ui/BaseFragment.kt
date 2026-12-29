package ch.remaker.restart.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import ch.remaker.restart.data.Constants
import ch.remaker.restart.data.Prefs
import ch.remaker.restart.helper.ColorWallpaper
import ch.remaker.restart.helper.updateAllWidgets
import ch.remaker.restart.helper.utils.SystemBarObserver

open class BaseFragment : Fragment() {

    private val prefs: Prefs by lazy { Prefs(requireContext()) }

    private val systemBarObserver: SystemBarObserver by lazy { SystemBarObserver(prefs) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Attach the observer; lazy properties will initialize here
        lifecycle.addObserver(systemBarObserver)

        updateAllWidgets(requireContext())

        val themeMode = when (prefs.appTheme) {
            Constants.Theme.Light -> AppCompatDelegate.MODE_NIGHT_NO
            Constants.Theme.Dark -> AppCompatDelegate.MODE_NIGHT_YES
            Constants.Theme.System -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        }
        AppCompatDelegate.setDefaultNightMode(themeMode)
    }

    override fun onStart() {
        super.onStart()
        // The background colour as wallpaper: checked off the main thread, set only when it is not there yet
        if (prefs.forceWallpaper) ColorWallpaper.ensure(requireContext())
    }
}

