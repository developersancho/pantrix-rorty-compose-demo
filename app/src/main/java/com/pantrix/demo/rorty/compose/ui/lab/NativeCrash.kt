package com.pantrix.demo.rorty.compose.ui.lab

/**
 * Crash Lab's door into native code: `crash()` dereferences null inside the app's own `libcrashlab.so`
 * (see `src/main/cpp/crashlab.c`). Unlike `Process.sendSignal`, the fault happens in a library the app
 * ships, so its frames can be symbolicated to function, file and line once the Gradle plugin has
 * uploaded the unstripped library.
 */
object NativeCrash {
    init {
        System.loadLibrary("crashlab")
    }

    external fun crash()
}
