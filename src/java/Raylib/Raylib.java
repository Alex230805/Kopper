package src.java.Raylib;


public class Raylib{
	public native void InitWindow(int width, int height, long lowb_title_ptr, long highb_title_ptr);
	public native void CloseWindow();
	public native boolean WindowShouldClose();
	public native void BeginDrawing();
	public native void EndDrawing();
	static{
		System.load("/usr/local/lib/libraymw.so");
	}
}
