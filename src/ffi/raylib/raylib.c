#include <src_java_Raylib_Raylib.h>
#include <stdio.h>
#include <stdlib.h>
#include <stdint.h>
#include "raylib.h"
#include <string.h>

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

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_DrawText(JNIEnv *jctx, jobject jobj, jlong text_lb, jlong text_hb, jint x, jint y, jint size, jlong color_lb, jlong color_hb){
	Color* color = (Color*)cast_ptr_from_232(color_lb, color_hb);
	char* text = (char*)cast_ptr_from_232(text_lb, text_hb);
	DrawText(text, x, y, size, *color);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_BeginMode3D(JNIEnv *jctx, jobject jobj, jlong camera_lb, jlong camera_hb){
	Camera* cam = (Camera*)cast_ptr_from_232(camera_lb, camera_hb);
	BeginMode3D(*cam);
}


JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_EndMode3D(JNIEnv * jctx, jobject jobj){
	EndMode3D();
}
JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_DrawCube(JNIEnv * jctx, jobject jobj, jlong pos_lb, jlong pos_hb, jfloat width, jfloat height, jfloat length, jlong color_lb, jlong color_hb){
	
	Vector3* pos = (Vector3*)cast_ptr_from_232(pos_lb, pos_hb);
	Color* color = (Color*)cast_ptr_from_232(color_lb, color_hb);
	DrawCube(*pos, width, height, length, *color);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_DrawCubeWires(JNIEnv * jctx, jobject jobj, jlong pos_lb, jlong pos_hb, jfloat width, jfloat height, jfloat length, jlong color_lb, jlong color_hb){
	Vector3* pos = (Vector3*)cast_ptr_from_232(pos_lb, pos_hb);
	Color* color = (Color*)cast_ptr_from_232(color_lb, color_hb);
	DrawCubeWires(*pos, width, height, length, *color);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_DrawFPS(JNIEnv *jctx, jobject jobj, jint x, jint y){
	DrawFPS(x,y);
}
JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_UpdateCamera(JNIEnv *jctx, jobject jobj, jlong cam_lb, jlong cam_hb, jint mode){
	Camera3D* cam = (Camera3D*)cast_ptr_from_232(cam_lb, cam_hb);
	UpdateCamera(cam, mode);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_DisableCursor(JNIEnv *jctx, jobject jobj){
	DisableCursor();
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_GenMeshCube(JNIEnv *jctx, jobject jobj, jlong mesh_lb, jlong mesh_hb, jfloat width, jfloat height, jfloat length){
	
	Mesh mesh = GenMeshCube(width, height, length);
	Mesh* dest_mesh = (Mesh*)cast_ptr_from_232(mesh_lb, mesh_hb);
	memcpy(dest_mesh, &mesh, sizeof(Mesh));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_LoadModelFromMesh(JNIEnv *jctx, jobject jobj, jlong model_lb, jlong model_hb, jlong mesh_lb, jlong mesh_hb){
	Model* m = (Model*)cast_ptr_from_232(model_lb, model_hb);
	Mesh* mesh = (Mesh*)cast_ptr_from_232(mesh_lb, mesh_hb);
	Model local_model = LoadModelFromMesh(*mesh);
	memcpy(m, &local_model, sizeof(Model));
  }

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_UnloadModel(JNIEnv *jctx, jobject jobj, jlong model_lb, jlong model_hb){
	Model* m = (Model*)cast_ptr_from_232(model_lb, model_hb);
	UnloadModel(*m);
}
