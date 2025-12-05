
import src.java.Raylib.Raylib;
import src.java.Allocator.Allocator;
import java.util.concurrent.*;
import java.util.*;
import java.io.*;
import src.java.Kopper.*;

public class kopper{
	public static Raylib rl = new Raylib();
	public static Allocator mem = new Allocator();
	private int width = 0;
	private int height = 0;
	private long Color_background_lowb = 0;
	private long Color_background_highb = 0;
	public String title = null;

	private int playerX = 0;
	private int playerY = 0;
	private int playerSize = 100;
	private long player_color_highb = 0;
	private long player_color_lowb = 0;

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
			long title_ptr = mem.getSegmentAdr(mem.allocCString(title));
			printf("Initializing window..\n");
			rl.InitWindow(this.width, this.height, title_ptr&0xFFFFFFFF, (title_ptr>>32)&0xFFFFFFFF);
			rl.SetTargetFPS(60);
			printf("creating C structure background color\n");
			long Color_background_ptr = GameUtils.defineColor(mem, 0x20, 0x20, 0x20);
			this.Color_background_lowb = (Color_background_ptr & 0xFFFFFFFF);
			this.Color_background_highb = ((Color_background_ptr >> 32) & 0xFFFFFFFF);	
			
			playerSize = 100;
			playerX = (this.width/2)-playerSize/2;
			playerY = (this.height/2)-playerSize/2;
			long block_color = GameUtils.defineColor(mem, 0xFF, 0x00, 0x00);
			this.player_color_lowb = block_color & 0xFFFFFFFF;
			this.player_color_highb = (block_color >> 32) &  0xFFFFFFFF;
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
			rl.ClearBackground(this.Color_background_lowb, this.Color_background_highb);

			if(playerY > height - playerSize){
				playerDir.y = -1;
			}
			if(playerY < 0){
				playerDir.y = 1;
			}
			if(playerX > width - playerSize){
				playerDir.x = -1;
			}
			if(playerX < 0){
				playerDir.x = 1;
			}

			playerX += (playerDir.x * velocity);
			playerY += (playerDir.y * velocity);

			rl.DrawRectangle(playerX, playerY, playerSize, playerSize,this.player_color_lowb, this.player_color_highb);
			rl.EndDrawing();
		}catch(Exception ex){
			throw ex;	
		}
	}

	public void close(){
		rl.CloseWindow();
	}

	public static void printf(String str, Object ...obj){
		System.out.printf(str, obj);
	}
}
