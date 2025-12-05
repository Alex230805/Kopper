#include <src_java_Raylib_Raylib.h>
#include <stdio.h>
#include <stdlib.h>
#include "raylib.h"

void* cast_ptr_from_232(uint32_t lowb, uint32_t highb){
	unsigned long long store =  (uint64_t)highb<<32 | lowb;
	return (void*)(store);
}


JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_InitWindow(JNIEnv *jctx, jobject jobj, jint width, jint height, jlong lowb, jlong highb){
	const char* title = (const char*)cast_ptr_from_232(lowb, highb);
	return InitWindow((int)width, (int)height, title);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_CloseWindow(JNIEnv *jctx, jobject jobj){
	return CloseWindow();
}


JNIEXPORT jboolean JNICALL Java_src_java_Raylib_Raylib_WindowShouldClose(JNIEnv * jctx, jobject jobj){
	return WindowShouldClose();
}


JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_BeginDrawing(JNIEnv * jctx, jobject jobj){
	return BeginDrawing();
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_EndDrawing(JNIEnv * jctx, jobject jobj){
	return EndDrawing();
}


