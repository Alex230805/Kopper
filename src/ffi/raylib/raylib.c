#include <src_java_Raylib_Raylib.h>
#include <stdio.h>
#include <stdlib.h>
#include <stdint.h>
#include "raylib.h"
#include "raymath.h"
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

JNIEXPORT jfloat JNICALL Java_src_java_Raylib_Raylib_MatrixDeterminant(JNIEnv *jctx, jobject jobj, jlong matrix_lb, jlong matrix_hb){
	Matrix* m = (Matrix*)cast_ptr_from_232(matrix_lb, matrix_hb);
	return MatrixDeterminant(*m);
}

JNIEXPORT jfloat JNICALL Java_src_java_Raylib_Raylib_MatrixTrace(JNIEnv *jctx, jobject jobj, jlong matrix_lb, jlong matrix_hb){
	Matrix* m = (Matrix*)cast_ptr_from_232(matrix_lb, matrix_hb);
	return MatrixTrace(*m);
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixTranspose(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jlong ms_lb, jlong ms_hb){
	Matrix* ms = (Matrix*)cast_ptr_from_232(ms_lb, ms_hb);
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);

	Matrix matrix = MatrixTranspose(*ms);
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixInvert(JNIEnv *jctx, jobject jobj,  jlong md_lb, jlong md_hb, jlong ms_lb, jlong ms_hb){
	Matrix* ms = (Matrix*)cast_ptr_from_232(ms_lb, ms_hb);
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);

	Matrix matrix = MatrixInvert(*ms);
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixIdentity(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Matrix matrix = MatrixIdentity();
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixAdd(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jlong ml_lb, jlong ml_hb, jlong mr_lb, jlong mr_hb){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Matrix* ml = (Matrix*)cast_ptr_from_232(ml_lb, ml_hb);
	Matrix* mr = (Matrix*)cast_ptr_from_232(mr_lb, mr_hb);
	Matrix matrix = MatrixAdd(*ml, *mr);
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixSubtract(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jlong ml_lb, jlong ml_hb, jlong mr_lb, jlong mr_hb){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Matrix* ml = (Matrix*)cast_ptr_from_232(ml_lb, ml_hb);
	Matrix* mr = (Matrix*)cast_ptr_from_232(mr_lb, mr_hb);
	Matrix matrix = MatrixSubtract(*ml, *mr);
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixMultiply(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jlong ml_lb, jlong ml_hb, jlong mr_lb, jlong mr_hb){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Matrix* ml = (Matrix*)cast_ptr_from_232(ml_lb, ml_hb);
	Matrix* mr = (Matrix*)cast_ptr_from_232(mr_lb, mr_hb);
	Matrix matrix = MatrixMultiply(*ml, *mr);
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixTranslate(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jfloat x, jfloat y, jfloat z){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Matrix matrix = MatrixTranslate(x,y,z);
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixRotate(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jlong axis_lb, jlong axis_hb, jfloat angle){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Vector3* axis = (Vector3*)cast_ptr_from_232(axis_lb, axis_hb);
	Matrix matrix = MatrixRotate(*axis,angle);
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixRotateX(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jfloat angle){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Matrix matrix = MatrixRotateX(angle);
	memcpy(md, &matrix, sizeof(Matrix));
}

JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixRotateY(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jfloat angle){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Matrix matrix = MatrixRotateY(angle);
	memcpy(md, &matrix, sizeof(Matrix));
}


JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixRotateZ(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jfloat angle){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Matrix matrix = MatrixRotateZ(angle);
	memcpy(md, &matrix, sizeof(Matrix));
}

/*
 * Class:     src_java_Raylib_Raylib
 * Method:    MatrixRotateXYZ
 * Signature: (JJJJ)V
 */
JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixRotateXYZ(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jlong axis_lb, jlong axis_hb){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Vector3* axis = (Vector3*)cast_ptr_from_232(axis_lb, axis_hb);
	Matrix matrix = MatrixRotateXYZ(*axis);
	memcpy(md, &matrix, sizeof(Matrix));
}
/*
 * Class:     src_java_Raylib_Raylib
 * Method:    MatrixRotateZYX
 * Signature: (JJJJ)V
 */
JNIEXPORT void JNICALL Java_src_java_Raylib_Raylib_MatrixRotateZYX(JNIEnv *jctx, jobject jobj, jlong md_lb, jlong md_hb, jlong axis_lb, jlong axis_hb){
	Matrix* md = (Matrix*)cast_ptr_from_232(md_lb, md_hb);
	Vector3* axis = (Vector3*)cast_ptr_from_232(axis_lb, axis_hb);
	Matrix matrix = MatrixRotateZYX(*axis);
	memcpy(md, &matrix, sizeof(Matrix));
}


