package src.java.Raylib;


public class Raylib{
	public native int getRawFloat(float x);
	public native float readRawFloat(int x);
	public native void SetTargetFPS(int fps);
	public native void InitWindow(int width, int height, long lowb_title_ptr, long highb_title_ptr);
	public native void CloseWindow();
	public native boolean WindowShouldClose();
	public native void BeginDrawing();
	public native void EndDrawing();
	public native void ClearBackground(long lowb, long highb);
	public native void DrawRectangle(int posX, int posY, int width, int height, long lowb, long highb);
	static{
		System.load("/usr/local/lib/libraymw.so");
	}
}
