package src.java.Kopper;

import src.java.Allocator.Allocator;
import src.java.Raylib.Raylib;
import java.util.*;

public interface GameUtils{
	public static Raylib l = new Raylib();

	public static long defineColor(Allocator mem, int r, int g, int b, int a) throws Exception{
		long adr = 0x00;
		try{
			int color = mem.allocRaw(4);
			mem.write(color, 0, (byte)r);
			mem.write(color, 1, (byte)g);
			mem.write(color, 2, (byte)b);
			mem.write(color, 3, (byte)a);
			adr = mem.getSegmentAdr(color);
		}catch(Exception ex){
			throw ex;
		}
		return 	adr;
	}
	
	public static long defineColor(Allocator mem, int r, int g, int b) throws Exception{
		long adr = 0x00;
		try{
			int color = mem.allocRaw(4);
			mem.write(color, 0, (byte)r);
			mem.write(color, 1, (byte)g);
			mem.write(color, 2, (byte)b);
			mem.write(color, 3, (byte)0xFF);
			adr = mem.getSegmentAdr(color);
		}catch(Exception ex){
			throw ex;
		}
		return 	adr;
	}

	public static long defineVector2(float x, float y) throws Exception{
		long adr = 0x00;
		return adr;
	}
}
