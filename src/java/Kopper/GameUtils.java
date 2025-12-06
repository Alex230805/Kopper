package src.java.Kopper;

import src.java.Allocator.Allocator;
import src.java.Raylib.Raylib;
import java.util.*;

public interface GameUtils{
	public static Raylib l = new Raylib();

	public static int defineColor(Allocator mem, byte r, byte g, byte b, byte a) throws Exception{
		int color = -1;
		try{
			color = mem.allocRaw(4);
			mem.write(color, 0, (byte)r);
			mem.write(color, 1, (byte)g);
			mem.write(color, 2, (byte)b);
			mem.write(color, 3, (byte)a);
		}catch(Exception ex){
			throw ex;
		}
		return color;
	}
	
	public static int defineColor(Allocator mem, byte r, byte g, byte b) throws Exception{
		int color = -1;
		try{
			color = defineColor(mem,r,g,b, (byte)0xFF);
		}catch(Exception ex){
			throw ex;
		}
		return color;
	}

	public static int defineColor(Allocator mem, Color c) throws Exception{
		int color = -1;
		try{
			color = defineColor(mem, c.r, c.g, c.b, c.a);
		}catch(Exception ex){
			throw ex;	
		}
		return color;
	}

	public static long[] allocColor(Allocator mem,Color c) throws Exception{
		long[] adr = null;
		try{
			adr = GameUtils.objToPtr(mem,GameUtils.defineColor(mem, c));
		}catch(Exception ex){
			throw ex;
		}
		return 	adr;
	}

	public static int defineVector2(Raylib l, Allocator mem, Vector2 v) throws Exception{
		int va = 0;
		try{
			byte[] x = intToByteArray((int)l.getRawFloat(v.x));
			byte[] y = intToByteArray((int)l.getRawFloat(v.y));
			va = mem.allocArray(v.getByteSize());
			for(int i=0;i<x.length;i++){
				mem.write(va, i, x[i]);
			}
			for(int i=0;i<y.length;i++){
				mem.write(va, i+x.length, y[i]);
			}
		}catch(Exception ex){
			throw ex;
		}
		return va;
	}


	public static int defineVector3(Raylib l, Allocator mem, Vector3 v) throws Exception{
		int va = 0;
		try{
			byte[] x = intToByteArray((int)l.getRawFloat(v.x));
			byte[] y = intToByteArray((int)l.getRawFloat(v.y));
			byte[] z = intToByteArray((int)l.getRawFloat(v.z));
			va = mem.allocArray(v.getByteSize());
			for(int i=0;i<x.length;i++){
				mem.write(va, i, x[i]);
			}
			for(int i=0;i<y.length;i++){
				mem.write(va, i+x.length, y[i]);
			}
			for(int i=0;i<z.length;i++){
				mem.write(va, i+(x.length+y.length), z[i]);
			}
		}catch(Exception ex){
			throw ex;
		}
		return va;
	}

	public static Vector2 readVector2(Raylib l,Allocator mem, int va) throws Exception{
		Vector2 v = new Vector2();
		int x = 0;
		int y = 0;
		try{
			for(int i=0;i<4;i++){
				x = x | ((mem.read(va,i) << (i*8) & 0xFF));
			}
			for(int i=0;i<4;i++){
				y = y | ((mem.read(va+4,i) << (i*8) & 0xFF));
			}
		}catch(Exception ex){
			throw ex;
		}
		v.x = l.readRawFloat(x);
		v.y = l.readRawFloat(y);
		return v;
	}
	
	public static Vector3 readVector3(Raylib l,Allocator mem, int va) throws Exception{
		Vector3 v = new Vector3();
		int x = 0;
		int y = 0;
		int z = 0;
		try{
			for(int i=0;i<4;i++){
				x = x | ((mem.read(va,i) << (i*8) & 0xFF));
			}
			for(int i=0;i<4;i++){
				y = y | ((mem.read(va+4,i) << (i*8) & 0xFF));
			}
			for(int i=0;i<4;i++){
				z = z | ((mem.read(va+8,i) << (i*8) & 0xFF));
			}
		}catch(Exception ex){
			throw ex;
		}
		v.x = l.readRawFloat(x);
		v.y = l.readRawFloat(y);
		v.z = l.readRawFloat(z);
		return v;
	}

	public static byte[] intToByteArray(int x){
		byte[] ax = new byte[4];
		for(int i=0;i<4;i++){
			ax[i] = (byte)(x>>(i*8) & 0xFF);
		}
		return ax;
	}

	public static int byteArrayToInt(byte[] ax){
		int x = 0;
		for(int i=0;i<4;i++){
			x = x | ((ax[i] << (i*8) & 0xFF));
		}
		return x;
	}

	public static long[] objToPtr(Allocator mem, int calloc_obj) throws Exception{
		long adr = 0x00;
		try{
			adr = mem.getSegmentAdr(calloc_obj);
		}catch(Exception ex){
			throw ex;
		}
		return new long[]{adr & 0xFFFFFFFF, (adr >> 32) & 0xFFFFFFFF};
	}
}
