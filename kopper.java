
import src.java.Raylib.Raylib;
import src.java.Allocator.Allocator;
import java.util.concurrent.*;
import java.util.*;
import java.io.*;
import src.java.Kopper.*;

public class kopper implements ColorPalette{
	public static Raylib rl = new Raylib();
	public static Allocator mem = new Allocator();
	public Color background_color = null;
	public String title = null;
	public int width = 0;
	public int height = 0;

	public Camera3D cam = null;

	public List<Color> clist = new ArrayList();
	public static ScheduledThreadPoolExecutor threadPool = null;
	
	public Vector3 cube_pos = null;
	public Color cube_color = null;
	public Color cube_cage = null;
	public Color cube_border = null;
	
	public Vector3 cube_pos_1 = null;
	public Color cube_color_1 = null;
	public Color cube_cage_1 = null;
	public Color cube_border_1 = null;

	public Counter counter_0 = null;
	public Counter counter_1 = null;

	public kopper(int width, int height, String title){
		this.width = width;
		this.height = height;
		this.title = new String(title);
	}

	public static void main(String args[]){
		try{
			kopper gl = new kopper(800, 600, "Kopper");
			threadPool =  new ScheduledThreadPoolExecutor(2);
			gl.start();
			threadPool.scheduleAtFixedRate(gl.counter_0,0,500,TimeUnit.MILLISECONDS);
			threadPool.scheduleAtFixedRate(gl.counter_1,0,500,TimeUnit.MILLISECONDS);
			while(gl.active()){	
				gl.run();
			}
			gl.close();
			threadPool.shutdown();
		}catch(Exception ex){
			printf(ex.toString());
			ex.printStackTrace();
		}
	}

	
	public void start() throws Exception{
		try{
			background_color = new Color(0x20, 0x20,0x20);
			allocColor(background_color);
			
			long title_ptr = mem.getSegmentAdr(mem.allocCString(title));
			this.printf("Initializing window..\n");
			rl.InitWindow(this.width, this.height, title_ptr&0xFFFFFFFF, (title_ptr>>32)&0xFFFFFFFF);
			rl.DisableCursor();
			cam = new Camera3D(new float[]{0f,0.0f,10.0f}, new float[]{0f,0f,0f}, new float[]{0f, 1f, 0f}, 30, 0);
			allocCamera3D(cam);

			clist.add(new Color(LIGHTGRAY));
			clist.add(new Color(GRAY));	 
			clist.add(new Color(DARKGRAY)); 
			clist.add(new Color(YELLOW));	 
			clist.add(new Color(GOLD));	 
			clist.add(new Color(ORANGE));	 
			clist.add(new Color(PINK));	 
			clist.add(new Color(RED));		 
			clist.add(new Color(MAROON));	 
			clist.add(new Color(GREEN));	 
			clist.add(new Color(LIME));	 
			clist.add(new Color(DARKGREEN));
			clist.add(new Color(SKYBLUE));	 
			clist.add(new Color(BLUE));	 
			clist.add(new Color(DARKBLUE));
			clist.add(new Color(PURPLE));	 
			clist.add(new Color(VIOLET));	 
			clist.add(new Color(DARKPURPLE));
			clist.add(new Color(BEIGE));	 
			clist.add(new Color(BROWN));	 
			clist.add(new Color(DARKBROWN));
			clist.add(new Color(WHITE));	 
			clist.add(new Color(BLACK));	 
			clist.add(new Color(MAGENTA));	 
			clist.add(new Color(RAYWHITE)); 

			for(int i=0;i<clist.size();i++){
				allocColor(clist.get(i));
			}
			counter_0 = new Counter(0, clist.size());
			counter_1 = new Counter(3, clist.size());

			cube_pos = new Vector3(0f,0f,0f);
			allocVector3(cube_pos);
			cube_color = clist.get(counter_0.i);
			allocColor(cube_color);
			cube_cage = new Color(WHITE);
			allocColor(cube_cage);
			cube_border = new Color(RED);
			allocColor(cube_border);
			
			cube_pos_1 = new Vector3((float)cube_pos.x - 1.7f,(float)cube_pos.y,(float)cube_pos.z);
			allocVector3(cube_pos_1);
			cube_color_1 = clist.get(counter_1.i);
			cube_cage_1 = new Color(WHITE);
			allocColor(cube_cage_1);
			cube_border_1 = new Color(RED);
			allocColor(cube_border_1);


			rl.SetTargetFPS(60);
			

		}catch(Exception ex){
			throw ex;	
		}
	}
	
	public boolean active(){
		return !rl.WindowShouldClose();
	}

	public void run() throws Exception{
		try{
			rl.UpdateCamera(cam.struct_adr[0], cam.struct_adr[1], (int)CameraMode.CAMERA_FREE);
			rl.BeginDrawing();
			rl.ClearBackground(this.background_color.struct_adr[0], this.background_color.struct_adr[1]);

			cube_color = clist.get(counter_0.i);
			cube_color_1 = clist.get(counter_1.i);
			rl.BeginMode3D(cam.struct_adr[0], cam.struct_adr[1]);
			rl.DrawCube(cube_pos.struct_adr[0], cube_pos.struct_adr[1], 1, 1, 1, cube_color.struct_adr[0], cube_color.struct_adr[1]);
			rl.DrawCubeWires(cube_pos.struct_adr[0], cube_pos.struct_adr[1], 1.1f, 1.1f, 1.1f, cube_cage.struct_adr[0], cube_cage.struct_adr[1]);
			rl.DrawCubeWires(cube_pos.struct_adr[0], cube_pos.struct_adr[1], 1.7f, 1.7f, 1.7f, cube_border.struct_adr[0], cube_border.struct_adr[1]);
			
			rl.DrawCube(cube_pos_1.struct_adr[0], cube_pos_1.struct_adr[1], 1, 1, 1, cube_color_1.struct_adr[0], cube_color_1.struct_adr[1]);
			rl.DrawCubeWires(cube_pos_1.struct_adr[0], cube_pos_1.struct_adr[1], 1.1f, 1.1f, 1.1f, cube_cage_1.struct_adr[0], cube_cage_1.struct_adr[1]);
			rl.DrawCubeWires(cube_pos_1.struct_adr[0], cube_pos_1.struct_adr[1], 1.7f, 1.7f, 1.7f, cube_border_1.struct_adr[0], cube_border_1.struct_adr[1]);
			
			rl.EndMode3D();

			plotPlainText("Hello Kopper", new int[]{10,10,30}, WHITE);
			rl.DrawFPS(10,50);
			rl.EndDrawing();
		}catch(Exception ex){
			throw ex;
		}
	}

	public void close(){
		rl.CloseWindow();
	}
	
	// static methods

	public static void plotPlainText(String str, int[] config, int[] color) throws Exception{
		try{
			GameUtils.plotPlainText(mem, str, config, color);
		}catch(Exception ex){
			throw ex;
		}
	}
	
	public static void printf(String str, Object ...obj){
		System.out.printf(str, obj);
	}
	
	public static void allocColor(Color c) throws Exception{
		try{
			GameUtils.allocColor(mem,c);
		}catch(Exception ex){
			throw ex;	
		}
	}

	public static void allocCamera3D(Camera3D cam) throws Exception{
		try{
			GameUtils.allocCamera3D(mem,cam);
		}catch(Exception ex){
			throw ex;
		}
	}

	public static void allocVector3(Vector3 v) throws Exception{
		try{
			GameUtils.allocVector3(mem, v);
		}catch(Exception ex){
			throw ex;
		}
	}
	public static void overrideCamera3D(Camera3D cam) throws Exception{
		try{
			GameUtils.overrideCamera3D(mem,cam);
		}catch(Exception ex){
			throw ex;
		}
	}
}
