#include <src_java_Raylib_Raylib.h>
#include <stdio.h>
#include <stdlib.h>
#include "raylib.h"

void* cast_ptr_from_232(uint32_t lowb, uint32_t highb){
	unsigned long long store =  (uint64_t)highb<<32 | lowb;
	return (void*)(store);
}

JNIEXPORT jint JNICALL Java_src_java_Raylib_Raylib_getRawFloat(JNIEnv * jctx, jobject jobj, jfloat x){
	return *(uint32_t*)&x;
}
JNIEXPORT jfloat JNICALL Java_src_java_Raylib_Raylib_readRawFloat(JNIEnv *jctx, jobject jobj, jint x){
	return *(int*)&x;
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_InitWindow(JNIEnv *jctx, jobject jobj, jint width, jint height, jlong lowb, jlong highb){
	const char* title = (const char*)cast_ptr_from_232(lowb, highb);
	printf("Initializing Window, welcome to '%s', width: %d, height: %d\n", title, width, height);
	InitWindow((int)width, (int)height, title);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_CloseWindow(JNIEnv *jctx, jobject jobj){
	printf("Closing Window\n");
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


JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_ClearBackground(JNIEnv *jctx, jobject jobj, jlong lowb, jlong highb){
	Color* color = (Color*)cast_ptr_from_232(lowb, highb);
	ClearBackground(*color);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_DrawRectangle(JNIEnv *jctx, jobject jobj, jint posX, jint posY, jint width, jint height, jlong lowb, jlong highb){
	Color* color = (Color*)cast_ptr_from_232(lowb, highb);
	DrawRectangle(posX, posY, width, height, *color);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_SetTargetFPS(JNIEnv *jctx, jobject jobj, jint fps){
	return SetTargetFPS(fps);
}
