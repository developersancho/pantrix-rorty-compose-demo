package com.pantrix.demo.rorty.compose.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

/**
 * Asks for the local network where this variant's backend is on it, as `10.0.2.2` is.
 *
 * Android 17 blocks such an address for an app with `targetSdk` 37 until the user allows it. The SDK does not ask by
 * itself: its events wait on the device, and nothing says so on the screen. They are sent once it is allowed.
 *
 * Call it once per start, not again when the activity is made anew, or a turn of the phone would ask a second time.
 */
fun ComponentActivity.askForLocalNetwork() {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.CINNAMON_BUN || !BuildVariant.current.allowInsecureConnection) return
    val permission = Manifest.permission.ACCESS_LOCAL_NETWORK
    if (ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED) return
    ActivityCompat.requestPermissions(this, arrayOf(permission), 0)
}
