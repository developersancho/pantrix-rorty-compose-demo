#include <jni.h>
#include <stddef.h>

/*
 * Three named frames between the JNI entry and the fault, so a symbolicated stack reads
 * crashlab_write_through_null <- crashlab_middle <- crashlab_outer <- Java_..._crash.
 * noinline keeps them apart in an optimised (RelWithDebInfo) build.
 */
__attribute__((noinline)) static void crashlab_write_through_null(volatile int *target) {
    *target = 42; /* SIGSEGV, SEGV_MAPERR at 0x0 */
}

__attribute__((noinline)) static void crashlab_middle(volatile int *target) {
    crashlab_write_through_null(target);
}

__attribute__((noinline)) static void crashlab_outer(void) {
    crashlab_middle((volatile int *) NULL);
}

JNIEXPORT void JNICALL
Java_com_pantrix_demo_rorty_compose_ui_lab_NativeCrash_crash(JNIEnv *env, jobject thiz) {
    (void) env;
    (void) thiz;
    crashlab_outer();
}
