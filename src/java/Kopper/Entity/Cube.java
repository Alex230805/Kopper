package src.java.Kopper.Entity;


import src.java.Kopper.Style.*;
import src.java.Kopper.Runnable.*;
import src.java.Kopper.*;
import src.java.Kopper.Runnable.*;
import src.java.Kopper.Math.*;
import src.java.Allocator.*;
import src.java.Raylib.*;


public class Cube{
	public Color color = null;
	public Color wire_color = null;
	public Vector3 position = null;
	public int size = 0;
	public Counter counter = null;

	public Cube(int posX, int posY,int posZ, int size, Color color, Color wire_color){
		this.position = new Vector3(posX, posY, posZ);
		this.size = size;
		this.color = new Color(color);
		this.wire_color = new Color(wire_color);
	}

	public void initCounter(int i, int limit){
		counter = new Counter(i, limit);
	}

	public void init(Allocator mem) throws Exception{
		try{
			GameUtils.allocVector3(mem, this.position);
			GameUtils.allocColor(mem, this.color);
			GameUtils.allocColor(mem, this.wire_color);
		}catch(Exception ex){
			throw ex;
		}
	}

	public Runnable getTask(){ return counter; }

	public void draw(Raylib rl){
		rl.DrawCube(position.struct_adr[0], position.struct_adr[1], size, size, size, color.struct_adr[0], color.struct_adr[1]);
		rl.DrawCubeWires(position.struct_adr[0], position.struct_adr[1], size, size, size, wire_color.struct_adr[0], wire_color.struct_adr[1]);
	}
}
