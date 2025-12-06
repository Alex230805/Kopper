
import src.java.Raylib.Raylib;
import src.java.Allocator.Allocator;
import java.util.concurrent.*;
import java.util.*;
import java.io.*;
import src.java.Kopper.*;

public class kopper implements ColorPalette{
	public static Raylib rl = new Raylib();
	public static Allocator mem = new Allocator();
	private int width = 0;
	private int height = 0;
	private Color background_color = null;
	public String title = null;

	private int counter = 0;
	private List<Color> color_list = new ArrayList();

	private int playerX = 0;
	private int playerY = 0;
	private int playerSize = 100;
	private Color player_color = null; 

	private Vector2 playerDir = null;
	private int velocity = 5;

	public kopper(int width, int height, String title){
		this.width = width;
		this.height = height;
		this.title = new String(title);
	}

	public static void main(String args[]){
		try{
			kopper gl = new kopper(800, 600, "Kopper");
			gl.start();
			while(gl.active()){	
				gl.run();
			}
			gl.close();
		}catch(Exception ex){
			printf(ex.toString());
			ex.printStackTrace();
		}
	}

	
	public void start() throws Exception{
		try{
			color_list.add(new Color(LIGHTGRAY));
			color_list.add(new Color(GRAY));
			color_list.add(new Color(DARKGRAY));
			color_list.add(new Color(YELLOW));
			color_list.add(new Color(GOLD));
			color_list.add(new Color(ORANGE));
			color_list.add(new Color(PINK));
			color_list.add(new Color(RED));
			color_list.add(new Color(MAROON));
			color_list.add(new Color(GREEN));
			color_list.add(new Color(LIME));
			color_list.add(new Color(DARKGREEN));
			color_list.add(new Color(SKYBLUE));
			color_list.add(new Color(BLUE));
			color_list.add(new Color(DARKBLUE));
			color_list.add(new Color(PURPLE));
			color_list.add(new Color(VIOLET));
			color_list.add(new Color(DARKPURPLE));
			color_list.add(new Color(BEIGE));
			color_list.add(new Color(BROWN));
			color_list.add(new Color(DARKBROWN));
			color_list.add(new Color(WHITE));
			color_list.add(new Color(BLACK));
			color_list.add(new Color(MAGENTA));
			color_list.add(new Color(RAYWHITE));

			player_color = color_list.get(counter); 
			background_color = new Color(0x20, 0x20,0x20);
			allocColor(background_color);
			
			for(int i=0;i<color_list.size();i++){
				allocColor(color_list.get(i));
			}

			long title_ptr = mem.getSegmentAdr(mem.allocCString(title));
			printf("Initializing window..\n");
			rl.InitWindow(this.width, this.height, title_ptr&0xFFFFFFFF, (title_ptr>>32)&0xFFFFFFFF);
			rl.SetTargetFPS(60);
			
			playerSize = 100;
			playerX = (this.width/2)-playerSize/2;
			playerY = (this.height/2)-playerSize/2;
			playerDir = new Vector2(1,1);

		}catch(Exception ex){
			throw ex;	
		}
	}
	
	public boolean active(){
		return !rl.WindowShouldClose();
	}

	public void run() throws Exception{
		try{
			rl.BeginDrawing();
			rl.ClearBackground(this.background_color.struct_adr[0], this.background_color.struct_adr[1]);

			if(playerY > height - playerSize){
				counter += 1;
				playerDir.y = -1;
			}
			if(playerY < 0){
				counter += 1;
				playerDir.y = 1;
			}
			if(playerX > width - playerSize){
				counter += 1;
				playerDir.x = -1;
			}
			if(playerX < 0){
				counter += 1;
				playerDir.x = 1;
			}
			if(counter < color_list.size()){
				player_color = color_list.get(counter);
			}else{
				counter = 0;
			}

			playerX += (playerDir.x * velocity);
			playerY += (playerDir.y * velocity);

			rl.DrawRectangle(playerX, playerY, playerSize, playerSize,player_color.struct_adr[0], player_color.struct_adr[1]);


			rl.EndDrawing();
		}catch(Exception ex){
			throw ex;	
		}
	}

	public void close(){
		rl.CloseWindow();
	}
	


	// static methods

	public static void allocColor(Color c) throws Exception{
		try{
			long[] adr = GameUtils.allocColor(mem, c);
			c.struct_adr = adr;
		}catch(Exception ex){
			throw ex;
		}
	}
	public static void printf(String str, Object ...obj){
		System.out.printf(str, obj);
	}
}
