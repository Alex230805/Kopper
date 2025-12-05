package src.java.Allocator;

import java.io.*;
import java.util.*;
import java.nio.ByteBuffer;

import java.lang.foreign.*;
import java.lang.invoke.*;
import jdk.jfr.*;

public class Allocator{
	private final Arena global_allocator = Arena.global();
	
	private ByteArrayOutputStream stream_out;
	private ObjectOutputStream obj_out;
	private ByteArrayInputStream stream_in;
	private ObjectInputStream obj_in;

	private List<MemorySegment> segment_list = new ArrayList();
	
	public Allocator(){}

	public int allocObj(Object j) throws Exception{
		try{
			stream_out = new ByteArrayOutputStream();
			obj_out= new ObjectOutputStream(stream_out);
			obj_out.writeObject(j);
			byte[] j_byte = stream_out.toByteArray();
			MemorySegment js = MemorySegment.ofArray(j_byte);
			MemorySegment s = global_allocator.allocate(ValueLayout.JAVA_BYTE, j_byte.length);
			MemorySegment.copy(js, ValueLayout.JAVA_BYTE, 0,s, ValueLayout.JAVA_BYTE, 0, j_byte.length);
			segment_list.add(s);
		}catch(Exception ex){
			throw ex;
		}
		return segment_list.size()-1;
	}


	public int allocArray(int size) throws Exception{
		try{
			byte[] s_array = ByteBuffer.allocate(size).array();
			allocObj(s_array);
		}catch(Exception ex){
			throw ex;
		}
		return segment_list.size()-1;
	}

	public int allocCPtrArray(long[] ptr) throws Exception{
		try{
			// NOTE: assuming we are working with 32 bit machine
			MemorySegment m = global_allocator.allocate(ValueLayout.JAVA_BYTE, ptr.length*8);
			for(int i=0;i<ptr.length;i++){
				long loc_ptr = ptr[i];
				for(int j=0;j<8;j++){
					write(m, (i*8)+j, (byte)((loc_ptr>>j*8) & 0xFF));
				}
			}
			segment_list.add(m);
		}catch(Exception ex){
			throw ex;
		}
		return segment_list.size()-1;
	}

	public int allocCString(String str) throws Exception{
		try{
			byte[] str_seq = str.getBytes();
			MemorySegment m = global_allocator.allocate(ValueLayout.JAVA_BYTE, str_seq.length+1);
			for(int i=0;i<str_seq.length; i++){
				write(m, i, str_seq[i]);
			}
			write(m, str_seq.length, (byte)'\0');
			segment_list.add(m);
		}catch(Exception ex){
			throw ex;
		}
		return segment_list.size()-1;
	}

	public int allocRaw(int size) throws Exception{
		try{
			MemorySegment m = global_allocator.allocate(ValueLayout.JAVA_BYTE, size);
			segment_list.add(m);
		}catch(Exception ex){
			throw ex;
		}
		return segment_list.size()-1;
	}



	public void reallocObj(Object j, int context_pos) throws Exception{
		try{
			stream_out = new ByteArrayOutputStream();
			obj_out= new ObjectOutputStream(stream_out);
			obj_out.writeObject(j);
			byte[] j_byte = stream_out.toByteArray();
			MemorySegment js = MemorySegment.ofArray(j_byte);
			MemorySegment s = global_allocator.allocate(ValueLayout.JAVA_BYTE, j_byte.length);
			MemorySegment.copy(js, ValueLayout.JAVA_BYTE, 0,s, ValueLayout.JAVA_BYTE, 0, j_byte.length);
			segment_list.remove(context_pos);
			segment_list.add(context_pos, s);
		}catch(Exception ex){
			throw ex;
		}
	}

	public MemorySegment getSegment(int pos) throws Exception{
		MemorySegment m = null;
		try{
		   	m = segment_list.get(pos);
		}catch(Exception ex){
			throw ex;
		}
		return m;
	}

	public byte read(MemorySegment m, int i) throws Exception{
		byte b = 0;
		try{
			b = m.get(ValueLayout.JAVA_BYTE, i);
		}catch(Exception ex){
			throw ex;
		}
		return b;
	}
	public byte read(int context_pos, int i) throws Exception{
		byte b = 0;
		try{
			MemorySegment m = segment_list.get(context_pos);
			b = m.get(ValueLayout.JAVA_BYTE, i);
		}catch(Exception ex){
			throw ex;
		}
		return b;
	}

	public void write(MemorySegment m, int i, byte d) throws Exception{
		try{
			m.setAtIndex(ValueLayout.JAVA_BYTE, i,d);
		}catch(Exception ex){
			throw ex;
		}
	}
	public void write(int context_pos, int i, byte d) throws Exception{
		try{
			MemorySegment m = segment_list.get(context_pos);
			m.setAtIndex(ValueLayout.JAVA_BYTE, i,d);
		}catch(Exception ex){
			throw ex;
		}
	}



	public void bulkWrite(MemorySegment m, byte d, int len) throws Exception{
		try{
			for(int i=0;i<len; i++){
				m.setAtIndex(ValueLayout.JAVA_BYTE, i, d);
			}
		}catch(Exception ex){
			throw ex;
		}
	}
	public void bulkWrite(int context_pos, byte d, int len) throws Exception{
		try{
			MemorySegment m = segment_list.get(context_pos);
			bulkWrite(m, d, len);
		}catch(Exception ex){
			throw ex;
		}
	}

	public void bulkWrite(int context_pos, byte[] d, int len) throws Exception{
		try{
			MemorySegment m = segment_list.get(context_pos);
			for(int i=0;i<len;i++){
				write(m,i,d[i]);
			}
		}catch(Exception ex){
			throw ex;
		}
	}

	public void arrayWrite(int context_pos, int i, byte d) throws Exception{
		try{
			byte[] array = (byte[])getObj(context_pos);
			int len = array.length;
			array[i] = d;
			reallocObj(array, context_pos);
		}catch(Exception ex){
			throw ex;
		}
	}
	public void arrayBulkWrite(int context_pos, byte d, int size) throws Exception{
		try{
			byte[] array = (byte[])getObj(context_pos);
			int len = array.length;
			for(int i=0;i<size;i++){
				array[i] = d;
			}
			reallocObj(array, context_pos);
		}catch(Exception ex){
			throw ex;
		}
	
	}
	public void dumpSegment(int context_pos) throws Exception{
		try{
			MemorySegment m = segment_list.get(context_pos);
			for(int i=0;i<m.byteSize();i++){
				System.out.printf("%d: 0x%x:\t%d\t'%c'\n", i, m.get(ValueLayout.JAVA_BYTE, i), m.get(ValueLayout.JAVA_BYTE, i),(char)m.get(ValueLayout.JAVA_BYTE, i));
			}
		}catch(Exception ex){
			throw ex;	
		}
	}
	public byte[] getSegmentDump(int context_pos) throws Exception{
		MemorySegment m = null;
		int size = 0;
		byte[] dump = null;
		try{
			m = segment_list.get(context_pos);
			size =(int)m.byteSize();
			dump = ByteBuffer.allocate(size).array();
			for(int i=0;i<size;i++){
				dump[i]  = m.get(ValueLayout.JAVA_BYTE, i);
			}
		}catch(Exception ex){
			throw ex;
		}
		return dump;
	}

	public void printArray(int context_pos) throws Exception{
		try{
			byte[] array = (byte[])getObj(context_pos);
			int len = array.length; 
			for(int i=0;i<len;i++){	
				System.out.printf("[%d]",array[i]);
			}
			System.out.printf("\n");
		}catch(Exception ex){
		
		}
	}

	public Object getObj(int context_pos) throws Exception{
		Object obj = null;
		try{
			MemorySegment m = segment_list.get(context_pos);
			byte[] buffer = ByteBuffer.allocate((int)m.byteSize()).array();
			for(int i=0;i<m.byteSize();i++){
				buffer[i] = m.get(ValueLayout.JAVA_BYTE, i);
			}
			stream_in = new ByteArrayInputStream(buffer);
			obj_in = new ObjectInputStream(stream_in);
			obj = obj_in.readObject();
		}catch(Exception ex){
			throw ex;
		}
		return obj;
	}

	public int getSegmentSize(int context_pos){ 
		int size = 0;
		try{
			size = (int)segment_list.get(context_pos).byteSize(); 
		}catch(Exception ex){ throw ex;}
		return size;
	}

	public long getSegmentAdr(int context_pos) throws Exception{
		long adr = -1;
		try{
			adr = segment_list.get(context_pos).address();
		}catch(Exception ex) {throw ex;}
		return adr;
	}

	public int getSegmentCount() throws Exception{
		int size = 0;
		try{
			size = segment_list.size();
		}catch(Exception ex){
			throw ex;
		}
		return size;
	}
}
