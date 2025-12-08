package src.java.Kopper;

import src.java.Allocator.Allocator;
import src.java.Raylib.Raylib;
import java.util.*;
import src.java.Exceptions.*;
import src.java.Kopper.Math.*;
import src.java.Kopper.Style.*;
import src.java.Kopper.Camera.*;
import src.java.Kopper.Model.*;

public interface GameUtils{
	public static Raylib l = new Raylib();

	public static void allocColor(Allocator mem,Color c) throws Exception{
		try{
			int pos = mem.allocRaw(c.getByteSize());
			writeColor(mem, pos, c);
			c.pos = pos;
			long adr = mem.getSegmentAdr(pos); 
			c.struct_adr = new long[]{adr&0xFFFFFFFF, (adr>>32) & 0xFFFFFFFF};
		}catch(Exception ex){
			throw new ColorStructAllocationException(ex.toString());
		}
	}

	public static void overrideColor(Allocator mem, Color c) throws Exception{
		try{
			writeColor(mem, c.pos, c);
		}catch(Exception ex){
			throw ex;
		}
	}

	private static void writeColor(Allocator mem, int pos, Color c) throws Exception{
		try{
			mem.write(pos, 0, (byte)c.r);
			mem.write(pos, 1, (byte)c.g);
			mem.write(pos, 2, (byte)c.b);
			mem.write(pos, 3, (byte)c.a);
		}catch(Exception ex){
			throw ex;
		}
	}

	// Camera3D memory block 

	private static void writeCamera3D(Allocator mem, int pos, Camera3D cam) throws Exception{
		try{
			allocVector3(mem, cam.position);
			allocVector3(mem, cam.target);
			allocVector3(mem, cam.up);
			byte[] cam_fov = intToByteArray((int)l.getRawFloat(cam.fov));
			byte[] cam_mode = intToByteArray(cam.projection);
			
			int tracker = 0;
			for(int i=0;i<mem.getSegmentSize(cam.position.pos); i++){
				mem.write(pos, i+tracker, mem.read(cam.position.pos, i));
			}
			tracker += mem.getSegmentSize(cam.position.pos);
			for(int i=0;i<mem.getSegmentSize(cam.target.pos); i++){
				mem.write(pos, i+tracker, mem.read(cam.target.pos, i));
			}
			tracker += mem.getSegmentSize(cam.target.pos);
			for(int i=0;i<mem.getSegmentSize(cam.up.pos); i++){
				mem.write(pos, i+tracker, mem.read(cam.up.pos, i));
			}
			tracker += mem.getSegmentSize(cam.up.pos);
			for(int i=0;i<cam_fov.length; i++){
				mem.write(pos, i+tracker, cam_fov[i]);
			}
			tracker += cam_fov.length;;
			for(int i=0;i<cam_mode.length; i++){
				mem.write(pos, i+tracker, cam_mode[i]);
			}
		}catch(Exception ex){
			throw ex;
		}
	}

	
	public static void allocCamera3D(Allocator mem, Camera3D cam) throws Exception{
		try{
			int pos = mem.allocRaw(cam.getByteSize());
			writeCamera3D(mem, pos, cam);
			cam.pos = pos;
			long adr = mem.getSegmentAdr(pos);
			cam.struct_adr = new long[]{adr & 0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}

	public static void overrideCamera3D(Allocator mem, Camera3D cam) throws Exception{
		try{
			writeCamera3D(mem, cam.pos, cam);
		}catch(Exception ex){
			throw ex;
		}
	}


	// Mesh memory block

	public static void allocMesh(Allocator mem, Mesh m) throws Exception{
		try{
			int pos = mem.allocRaw(m.getByteSize()); 
			writeMesh(mem, pos, m);
			m.pos = pos;
			long adr = mem.getSegmentAdr(pos);
			m.struct_adr = new long[]{adr&0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}

	public static void overrideMesh(Allocator mem, Mesh m) throws Exception{
		try{
			writeMesh(mem, m.pos, m);
		}catch(Exception ex){
			throw ex;	
		}
	}

	private static void writeMesh(Allocator mem, int pos, Mesh m) throws Exception{
		try{
			List<byte[]> pointer_ref = new ArrayList();	

			byte[] m_vertexCount = intToByteArray(m.vertexCount);		
			byte[] m_triangleCount = intToByteArray(m.triangleCount);
			pointer_ref.add(longToByteArray(m.vertices));    
			pointer_ref.add(longToByteArray(m.texcoords));   
			pointer_ref.add(longToByteArray(m.texcoords2));  
			pointer_ref.add(longToByteArray(m.normals));     
			pointer_ref.add(longToByteArray(m.tangents));	 
			pointer_ref.add(longToByteArray(m.colors));		 
			pointer_ref.add(longToByteArray(m.indices));	 
			pointer_ref.add(longToByteArray(m.animVertices));
			pointer_ref.add(longToByteArray(m.animNormals)); 
			pointer_ref.add(longToByteArray(m.boneIds));	 
			pointer_ref.add(longToByteArray(m.boneWeights)); 
			pointer_ref.add(longToByteArray(m.boneMatrices));

			byte[] m_boneCount = intToByteArray(m.boneCount);
			byte[] m_vaoId = intToByteArray(m.vaoId);

			byte[] m_vboId = longToByteArray(m.vboId);

			int tracker = 0;
			for(int i=0;i<m_vertexCount.length;i++){
				mem.write(pos, tracker+i, m_vertexCount[i]);
			}
			tracker += m_vertexCount.length;
			for(int i=0;i<m_triangleCount.length;i++){
				mem.write(pos, tracker+i, m_triangleCount[i]);
			}
			tracker += m_triangleCount.length;
			for(int i=0;i<pointer_ref.size();i++){
				byte[] local_buf = pointer_ref.get(i);
				for(int j=0;j<local_buf.length;j++){
					mem.write(pos, tracker+j, local_buf[j]);
				}
				tracker += local_buf.length;
			}
			for(int i=0;i<m_boneCount.length;i++){
				mem.write(pos, tracker+i, m_boneCount[i]);
			}
			tracker += m_boneCount.length;
			for(int i=0;i<m_vaoId.length;i++){
				mem.write(pos, tracker+i, m_vaoId[i]);
			}
			tracker += m_vaoId.length;
			for(int i=0;i<m_vboId.length;i++){
				mem.write(pos, tracker+i, m_vboId[i]);
			}	
		}catch(Exception ex){
			throw ex;
		}
	}

	// Vector memory block
	
	private static void writeVector3(Allocator mem, int pos, Vector3 v) throws Exception{
		try{
			byte[] x = intToByteArray((int)l.getRawFloat(v.x));
			byte[] y = intToByteArray((int)l.getRawFloat(v.y));
			byte[] z = intToByteArray((int)l.getRawFloat(v.z));
			for(int i=0;i<x.length;i++){
				mem.write(pos, i, x[i]);
			}
			for(int i=0;i<y.length;i++){
				mem.write(pos, i+x.length, y[i]);
			}
			for(int i=0;i<z.length;i++){
				mem.write(pos, i+(x.length+y.length), z[i]);
			}
		}catch(Exception ex){
			throw ex;
		}
	}
	private static void writeVector2(Allocator mem, int pos, Vector2 v) throws Exception{
		try{
			byte[] x = intToByteArray((int)l.getRawFloat(v.x));
			byte[] y = intToByteArray((int)l.getRawFloat(v.y));
			for(int i=0;i<x.length;i++){
				mem.write(pos, i, x[i]);
			}
			for(int i=0;i<y.length;i++){
				mem.write(pos, i+x.length, y[i]);
			}
		}catch(Exception ex){
			throw ex;
		}
	}


	public static void allocVector2(Allocator mem, Vector2 v) throws Exception{
		try{
			int pos = mem.allocRaw(v.getByteSize());
			writeVector2(mem, pos, v);
			v.pos = pos;
			long adr = mem.getSegmentAdr(pos);
			v.struct_adr = new long[]{adr&0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}
	public static void allocVector3(Allocator mem, Vector3 v) throws Exception{
		try{
			int pos = mem.allocRaw(v.getByteSize());
			writeVector3(mem, pos, v);
			v.pos = pos;
			long adr = mem.getSegmentAdr(pos);
			v.struct_adr = new long[]{adr&0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}


	public static Vector2 readVector2(Allocator mem, int va) throws Exception{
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
			throw new Vector2ReadException(ex.toString());
		}
		v.x = l.readRawFloat(x);
		v.y = l.readRawFloat(y);
		return v;
	}
	
	public static Vector3 readVector3(Allocator mem, int va) throws Exception{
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
			throw new Vector3ReadException(ex.toString());
		}
		v.x = l.readRawFloat(x);
		v.y = l.readRawFloat(y);
		v.z = l.readRawFloat(z);
		return v;
	}


	// Matrix memory block

	public static void allocMatrix(Allocator mem, Matrix m) throws Exception{
		try{
			int mp = mem.allocRaw(m.getByteSize());
			writeMatrix(mem, mp, m);
			long adr = mem.getSegmentAdr(mp);
			m.pos = mp;
			m.struct_adr = new long[]{adr&0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}

	public static void overrideMatrix(Allocator mem, Matrix m) throws Exception{
		try{
			writeMatrix(mem, m.pos, m);
		}catch(Exception ex){
			throw ex;
		}
	}


	private static void writeMatrix(Allocator mem,int pos, Matrix m) throws Exception{
		try{
			List<byte[]> elem = new ArrayList();
			elem.add(intToByteArray(l.getRawFloat(m.m0)));
			elem.add(intToByteArray(l.getRawFloat(m.m1)));
			elem.add(intToByteArray(l.getRawFloat(m.m2)));
			elem.add(intToByteArray(l.getRawFloat(m.m3)));
			elem.add(intToByteArray(l.getRawFloat(m.m4)));
			elem.add(intToByteArray(l.getRawFloat(m.m5)));
			elem.add(intToByteArray(l.getRawFloat(m.m6)));
			elem.add(intToByteArray(l.getRawFloat(m.m7)));
			elem.add(intToByteArray(l.getRawFloat(m.m8)));
			elem.add(intToByteArray(l.getRawFloat(m.m9)));
			elem.add(intToByteArray(l.getRawFloat(m.m10)));
			elem.add(intToByteArray(l.getRawFloat(m.m11)));
			elem.add(intToByteArray(l.getRawFloat(m.m12)));
			elem.add(intToByteArray(l.getRawFloat(m.m13)));
			elem.add(intToByteArray(l.getRawFloat(m.m14)));
			elem.add(intToByteArray(l.getRawFloat(m.m15)));
			int tracker = 0;
			for(int i=0;i<elem.size();i++){
				byte[] local_buf = elem.get(i);
				for(int j=0;j<local_buf.length;j++){
					mem.write(pos, j+tracker, local_buf[j]);
				}
				tracker += local_buf.length;
			}
		}catch(Exception ex){
			throw ex;
		}
	}

	// internal serialization functions

	private static byte[] intToByteArray(int x){
		byte[] ax = new byte[4];
		for(int i=0;i<4;i++){
			ax[i] = (byte)(x>>(i*8) & 0xFF);
		}
		return ax;
	}

	private static int byteArrayToInt(byte[] ax){
		int x = 0;
		for(int i=0;i<4;i++){
			x = x | ((ax[i] << (i*8) & 0xFF));
		}
		return x;
	}
	
	private static byte[] longToByteArray(long x){
		byte[] ax = new byte[8];
		for(int i=0;i<8;i++){
			ax[i] = (byte)(x>>(i*8) & 0xFF);
		}
		return ax;
	}

	private static long byteArrayToLong(byte[] ax){
		long x = 0;
		for(int i=0;i<8;i++){
			x = x | ((ax[i] << (i*8) & 0xFF));
		}
		return x;
	}


	// general purpose functions

	public static long[] objToPtr(Allocator mem, int calloc_obj) throws Exception{
		long adr = 0x00;
		try{
			adr = mem.getSegmentAdr(calloc_obj);
		}catch(Exception ex){
			throw new GenericMemorySegmentException("An error occurred while trying to read memory address of a MemorySegment: "+ex.toString());
		}
		return new long[]{adr & 0xFFFFFFFF, (adr >> 32) & 0xFFFFFFFF};
	}

	public static void plotPlainText(Allocator mem, String str, int[] config, int[] color) throws Exception{
		try{
			long str_adr = mem.getSegmentAdr(mem.allocCString(str));
			long[] string_ptr = {str_adr&0xFFFFFFFF, (str_adr>>32)&0xFFFFFFFF};
			Color c = new Color(color);
			allocColor(mem, c);
			l.DrawText(string_ptr[0], string_ptr[1], config[0], config[1], config[2], c.struct_adr[0], c.struct_adr[1]);
		}catch(Exception ex){
			throw ex;
		}
	}

	
	public static void printf(String str, Object ...obj){
		System.out.printf(str, obj);
	}
}
