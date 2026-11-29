#include <jni.h>
#include <android/log.h>

#define LOG_TAG "FFVN_DEMO"

#define LOGI(...) \
    __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)

extern "C"
JNIEXPORT void JNICALL
Java_com_ffvn_demo_MainActivity_nativeSetHeadshot(
    JNIEnv*, jobject, jboolean enabled) {

    LOGI("Headshot Demo: %s",
         enabled ? "ON" : "OFF");
}

extern "C"
JNIEXPORT void JNICALL
Java_com_ffvn_demo_MainActivity_nativeSetEsp(
    JNIEnv*, jobject, jboolean enabled) {

    LOGI("ESP Demo: %s",
         enabled ? "ON" : "OFF");
}
