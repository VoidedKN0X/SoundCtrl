package com.vknxworks.soundctrl.ui.nav
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.only

import com.vknxworks.soundctrl.container
import com.vknxworks.soundctrl.ui.theme.pulseBackground
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.vknxworks.soundctrl.ui.device.DeviceScreen
import com.vknxworks.soundctrl.ui.device.DevicesScreen
import com.vknxworks.soundctrl.ui.device.UpdateScreen
import com.vknxworks.soundctrl.ui.settings.SettingsScreen
import com.vknxworks.soundctrl.ui.settings.YouScreen

/** No tabs: the device list opens first; a device, its update page, You and Settings open on top. */
@Composable
fun AppRoot() {
    val navController = rememberNavController()
    val navigator = remember(navController) { Navigator(navController) }
    CompositionLocalProvider(LocalNavigator provides navigator) {
        if (com.vknxworks.soundctrl.ui.lock.AppLock.request == null) com.vknxworks.soundctrl.ui.components.SettingsNotice(androidx.compose.ui.platform.LocalContext.current.container.settings.safe)
        com.vknxworks.soundctrl.ui.components.NotSavedNotice(androidx.compose.ui.platform.LocalContext.current.container.settings.notSaved)
        Surface(Modifier.fillMaxSize().pulseBackground(), color = androidx.compose.ui.graphics.Color.Transparent, contentColor = androidx.compose.material3.MaterialTheme.colorScheme.onBackground) {
            NavHost(navController, startDestination = DevicesRoute, modifier = Modifier.windowInsetsPadding(sideInsets())) {
                composable<DevicesRoute> { DevicesScreen() }
                composable<DeviceRoute> { DeviceScreen(it.toRoute<DeviceRoute>().address) }
                composable<UpdateRoute> { UpdateScreen(it.toRoute<UpdateRoute>().address) }
                composable<YouRoute> { YouScreen() }
                composable<SettingsRoute> { SettingsScreen() }
            }
        }
    }
}

/**
 * Sideways, the navigation buttons and the camera cutout sit at the left or right edge: the screens keep clear of
 * them (the background still runs edge to edge).
 */
@Composable
private fun sideInsets(): androidx.compose.foundation.layout.WindowInsets =
    androidx.compose.foundation.layout.WindowInsets.navigationBars.union(androidx.compose.foundation.layout.WindowInsets.displayCutout)
        .only(androidx.compose.foundation.layout.WindowInsetsSides.Horizontal)
