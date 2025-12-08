package src.java.Kopper;

import src.java.Allocator.Allocator;
import src.java.Raylib.Raylib;
import java.util.*;
import src.java.Exceptions.*;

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
			throw new ColorStructAllocationException(ex.toString());
		}
		return color;
	}
	
	public static int defineColor(Allocator mem, byte r, byte g, byte b) throws Exception{
		int color = -1;
		try{
			color = defineColor(mem,r,g,b, (byte)0xFF);
		}catch(Exception ex){
			throw new ColorStructAllocationException(ex.toString());
		}
		return color;
	}

	public static int defineColor(Allocator mem, Color c) throws Exception{
		int color = -1;
		try{
			color = defineColor(mem, c.r, c.g, c.b, c.a);
		}catch(Exception ex){
			throw new ColorStructAllocationException(ex.toString());
		}
		c.pos = color;
		return color;
	}

	public static void allocColor(Allocator mem,Color c) throws Exception{
		long[] adr = null;
		try{
			adr = GameUtils.objToPtr(mem,GameUtils.defineColor(mem, c));
			c.struct_adr = adr;
		}catch(Exception ex){
			throw new ColorStructAllocationException(ex.toString());
		}
	}

	public static int defineVector2(Allocator mem, Vector2 v) throws Exception{
		int va = 0;
		try{
			byte[] x = intToByteArray((int)l.getRawFloat(v.x));
			byte[] y = intToByteArray((int)l.getRawFloat(v.y));
			va = mem.allocRaw(v.getByteSize());
			for(int i=0;i<x.length;i++){
				mem.write(va, i, x[i]);
			}
			for(int i=0;i<y.length;i++){
				mem.write(va, i+x.length, y[i]);
			}
		}catch(Exception ex){
			throw new Vector2AllocationException(ex.toString());
		}
		v.pos = va;
		return va;
	}

	public static void allocVector2(Allocator mem, Vector2 v) throws Exception{
		try{
			long adr = mem.getSegmentAdr(defineVector2(mem, v));
			v.struct_adr = new long[]{adr&0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}
	public static void allocVector3(Allocator mem, Vector3 v) throws Exception{
		try{
			long adr = mem.getSegmentAdr(defineVector3(mem, v));
			v.struct_adr = new long[]{adr&0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}


	public static int defineCamera3D(Allocator mem, Camera3D cam) throws Exception{
		int pos  = 0;
		try{
			pos = mem.allocRaw(cam.getByteSize());
			int cam_position = defineVector3(mem, cam.position);
			int cam_target = defineVector3(mem, cam.target);
			int cam_up = defineVector3(mem, cam.up);
			byte[] cam_fov = intToByteArray((int)l.getRawFloat(cam.fov));
			byte[] cam_mode = intToByteArray(cam.projection);
			
			int tracker = 0;
			for(int i=0;i<mem.getSegmentSize(cam_position); i++){
				mem.write(pos, i+tracker, mem.read(cam_position, i));
			}
			tracker += mem.getSegmentSize(cam_position);
			for(int i=0;i<mem.getSegmentSize(cam_target); i++){
				mem.write(pos, i+tracker, mem.read(cam_target, i));
			}
			tracker += mem.getSegmentSize(cam_target);
			for(int i=0;i<mem.getSegmentSize(cam_up); i++){
				mem.write(pos, i+tracker, mem.read(cam_up, i));
			}
			tracker += mem.getSegmentSize(cam_up);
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
		cam.pos = pos;
		return pos;
	}

	public static void overrideCamera3D(Allocator mem, Camera3D cam) throws Exception{
		try{
			int pos = cam.pos;
			int cam_position = defineVector3(mem, cam.position);
			int cam_target = defineVector3(mem, cam.target);
			int cam_up = defineVector3(mem, cam.up);
			byte[] cam_fov = intToByteArray((int)l.getRawFloat(cam.fov));
			byte[] cam_mode = intToByteArray(cam.projection);
			
			int tracker = 0;
			for(int i=0;i<mem.getSegmentSize(cam_position); i++){
				mem.write(pos, i+tracker, mem.read(cam_position, i));
			}
			tracker += mem.getSegmentSize(cam_position);
			for(int i=0;i<mem.getSegmentSize(cam_target); i++){
				mem.write(pos, i+tracker, mem.read(cam_target, i));
			}
			tracker += mem.getSegmentSize(cam_target);
			for(int i=0;i<mem.getSegmentSize(cam_up); i++){
				mem.write(pos, i+tracker, mem.read(cam_up, i));
			}
			tracker += mem.getSegmentSize(cam_up);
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
			long adr = mem.getSegmentAdr(defineCamera3D(mem, cam));
			cam.struct_adr = new long[]{adr & 0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}


	public static int defineVector3(Allocator mem, Vector3 v) throws Exception{
		int va = 0;
		try{
			byte[] x = intToByteArray((int)l.getRawFloat(v.x));
			byte[] y = intToByteArray((int)l.getRawFloat(v.y));
			byte[] z = intToByteArray((int)l.getRawFloat(v.z));
			va = mem.allocRaw(v.getByteSize());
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
			throw new Vector3AllocationException(ex.toString());
		}
		v.pos = va;
		return va;
	}

	
	public static int defineMesh(Allocator mem, Mesh m) throws Exception{
		int mp = 0;
		try{
			mp = mem.allocRaw(m.getByteSize());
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
				mem.write(mp, tracker+i, m_vertexCount[i]);
			}
			tracker += m_vertexCount.length;
			for(int i=0;i<m_triangleCount.length;i++){
				mem.write(mp, tracker+i, m_triangleCount[i]);
			}
			tracker += m_triangleCount.length;
			for(int i=0;i<pointer_ref.size();i++){
				byte[] local_buf = pointer_ref.get(i);
				for(int j=0;j<local_buf.length;j++){
					mem.write(mp, tracker+j, local_buf[j]);
				}
				tracker += local_buf.length;
			}
			for(int i=0;i<m_boneCount.length;i++){
				mem.write(mp, tracker+i, m_boneCount[i]);
			}
			tracker += m_boneCount.length;
			for(int i=0;i<m_vaoId.length;i++){
				mem.write(mp, tracker+i, m_vaoId[i]);
			}
			tracker += m_vaoId.length;
			for(int i=0;i<m_vboId.length;i++){
				mem.write(mp, tracker+i, m_vboId[i]);
			}

			m.pos = mp;
		}catch(Exception ex){
			throw ex;	
		}
		return mp;	
	}


	public static void allocMesh(Allocator mem, Mesh m) throws Exception{
		try{
			long adr = mem.getSegmentAdr(defineMesh(mem, m));
			m.struct_adr = new long[]{adr&0xFFFFFFFF, (adr>>32)&0xFFFFFFFF};
		}catch(Exception ex){
			throw ex;
		}
	}

	public static void overrideMesh(Allocator mem, Mesh m) throws Exception{
		try{
			int mp = m.pos; 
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
				mem.write(mp, tracker+i, m_vertexCount[i]);
			}
			tracker += m_vertexCount.length;
			for(int i=0;i<m_triangleCount.length;i++){
				mem.write(mp, tracker+i, m_triangleCount[i]);
			}
			tracker += m_triangleCount.length;
			for(int i=0;i<pointer_ref.size();i++){
				byte[] local_buf = pointer_ref.get(i);
				for(int j=0;j<local_buf.length;j++){
					mem.write(mp, tracker+j, local_buf[j]);
				}
				tracker += local_buf.length;
			}
			for(int i=0;i<m_boneCount.length;i++){
				mem.write(mp, tracker+i, m_boneCount[i]);
			}
			tracker += m_boneCount.length;
			for(int i=0;i<m_vaoId.length;i++){
				mem.write(mp, tracker+i, m_vaoId[i]);
			}
			tracker += m_vaoId.length;
			for(int i=0;i<m_vboId.length;i++){
				mem.write(mp, tracker+i, m_vboId[i]);
			}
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
	
	public static byte[] longToByteArray(long x){
		byte[] ax = new byte[8];
		for(int i=0;i<8;i++){
			ax[i] = (byte)(x>>(i*8) & 0xFF);
		}
		return ax;
	}

	public static long byteArrayToLong(byte[] ax){
		long x = 0;
		for(int i=0;i<8;i++){
			x = x | ((ax[i] << (i*8) & 0xFF));
		}
		return x;
	}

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
