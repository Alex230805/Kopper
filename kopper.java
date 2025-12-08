
import src.java.Raylib.Raylib;
import src.java.Allocator.Allocator;
import java.util.concurrent.*;
import java.util.*;
import java.io.*;
import src.java.Kopper.*;
import src.java.Kopper.Math.*;
import src.java.Kopper.Style.*;
import src.java.Kopper.Camera.*;
import src.java.Kopper.Model.*;
import src.java.Kopper.Runnable.*;
import src.java.Kopper.Entity.*;


public class kopper implements ColorPalette{
	public static Raylib rl = new Raylib();
	public static Allocator mem = new Allocator();
	public Color background_color = null;
	public String title = null;
	public int width = 0;
	public int height = 0;

	public Camera3D cam = null;

	public static ScheduledThreadPoolExecutor threadPool = null;
	
	public Vector3 cube_pos = null;
	public Color cube_color = null;
	public Color cube_cage = null;
	public Color cube_border = null;
	
	public Vector3 cube_pos_1 = null;
	public Color cube_color_1 = null;
	public Color cube_cage_1 = null;
	public Color cube_border_1 = null;

	public int entity_def_size = 1;
	public int entity_number = 10;
	public int entity_lines = 10;
	public List<List<Cube>> entity = new ArrayList();

	public kopper(int width, int height, String title){
		this.width = width;
		this.height = height;
		this.title = new String(title);
	}

	public static void main(String args[]){
		try{
			kopper gl = new kopper(800, 600, "Kopper");
			gl.start();
			threadPool =  new ScheduledThreadPoolExecutor(gl.entity_number*gl.entity_lines);
			for(int i=0;i<gl.entity_number;i++){
			}
			for(int i=0;i<gl.entity_lines;i++){
				List<Cube> local_list = gl.entity.get(i);
				for(int j=0;j<gl.entity_number;j++){
					threadPool.scheduleAtFixedRate(local_list.get(j).getTask(),0,500,TimeUnit.MILLISECONDS);
				}
			}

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
			ColorPalette.allocDefaultColors(mem);
		
			for(int i=0;i<entity_lines;i++){
				entity.add(new ArrayList<Cube>());
			}

			int xoffset = 0;
			int zoffset = 0;
			for(int i=0;i<entity_lines;i++){
				List<Cube> local_list = entity.get(i);
				for(int j=0;j<entity_number;j++){
					local_list.add(new Cube(xoffset, entity_def_size*-1,zoffset,entity_def_size, new Color(WHITE), new Color(WHITE)));
					xoffset += entity_def_size;
				}
				xoffset = 0;
				zoffset += entity_def_size;
			}

			for(int i=0;i<entity_lines;i++){
				List<Cube> local_list = entity.get(i);
				for(int j=0;j<entity_number;j++){
					local_list.get(j).init(mem);
				}
			}

			for(int i=0;i<entity_lines;i++){
				List<Cube> local_list = entity.get(i);
				for(int j=0;j<entity_number;j++){
					local_list.get(j).initCounter(j+(int)(i/2), color_list.size());
				}
			}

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
			
			for(int i=0;i<entity_lines;i++){
				List<Cube> local_list = entity.get(i);
				for(int j=0;j<entity_number;j++){
					Cube c = local_list.get(j);
					c.color = color_list.get(c.counter.i);
				}
			}
			
			rl.UpdateCamera(cam.struct_adr[0], cam.struct_adr[1], (int)CameraMode.CAMERA_FREE);
			rl.BeginDrawing();
			rl.ClearBackground(this.background_color.struct_adr[0], this.background_color.struct_adr[1]);

			rl.BeginMode3D(cam.struct_adr[0], cam.struct_adr[1]);
			
			for(int i=0;i<entity_lines;i++){
				List<Cube> local_list = entity.get(i);
				for(int j=0;j<entity_number;j++){
					local_list.get(j).draw(rl);	
				}
			}
			
			rl.EndMode3D();

			// UI informations 
			plotPlainText("Kopper: Alpha 1", new int[]{10,10,20}, WHITE);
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
