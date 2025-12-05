import src.java.Raylib.Raylib;
import src.java.Allocator.Allocator;
import java.util.concurrent.*;
import java.util.*;
import java.io.*;

public class kopper implements Runnable{
	public static Raylib rl = new Raylib();
	public static Allocator mem = new Allocator();
	public int width = 0;
	public int height = 0;
	public String title = null;

	public kopper(int widht, int height, String title){
		this.width = width;
		this.height = height;
		this.title = new String(title);
	}

	public static void main(String args[]){
		try{
			kopper gl = new kopper(400, 600, "Kopper");
			ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(16);
			gl.start();
			while(gl.active()){	
				scheduler.schedule(gl, 16, TimeUnit.MILLISECONDS);
			}
			scheduler.shutdown();
			gl.close();
		}catch(Exception ex){
			printf(ex.toString());
			ex.printStackTrace();
		}
	}
	
	public void start() throws Exception{
		try{
			long title_ptr = mem.getSegmentAdr(mem.allocCString(title));
			rl.InitWindow(400, 600, title_ptr&0xFFFFFFFF, (title_ptr>>32)&0xFFFFFFFF);
		}catch(Exception ex){
			throw ex;	
		}
	}
	
	public boolean active(){
		return !rl.WindowShouldClose();
	}

	public void run(){
		rl.BeginDrawing();

		rl.EndDrawing();
	}

	public void close(){
		rl.CloseWindow();
	}

	public static void printf(String str, Object ...obj){
		System.out.printf(str, obj);
	}
}
