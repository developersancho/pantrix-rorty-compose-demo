# Crash Lab's native library: one JNI call that crashes three named C functions deep, so a native
# crash has the app's OWN frames to symbolicate (the SDK reads the tombstone on the next launch; the
# Pantrix Gradle plugin uploads this library's unstripped copy for the backend).
cmake_minimum_required(VERSION 3.22.1)
project(crashlab C)

add_library(crashlab SHARED crashlab.c)

# Keep every call a real call: at -O2 (RelWithDebInfo) clang turns the three nested calls into tail
# calls and the stack shows only the innermost frame. The demo exists to show the whole chain.
target_compile_options(crashlab PRIVATE -fno-optimize-sibling-calls)

# 16 KB page alignment, as Android 15+ devices require.
target_link_options(crashlab PRIVATE "-Wl,-z,max-page-size=16384")
