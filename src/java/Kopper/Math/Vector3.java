package src.java.Kopper.Math;

import src.java.Kopper.Math.Vector2;
import src.java.Kopper.CompCStruct;

public class Vector3 extends CompCStruct{
	public float x;
	public float y;
	public float z;

	public Vector3(float x, float y, float z){
		this.x = x;
		this.y = y;
		this.z = z;
	}
	public Vector3(float x, float y){
		this.x = x;
		this.y = y;
		this.z = 0;
	}

	public Vector3(Vector2 v){
		this.x = v.x;
		this.y = v.y;
		this.z = 0;
	}

	public Vector3(){
		this.x = 0;
		this.y = 0;
		this.z = 0;
	}

	public Vector3(Vector3 v){
		this.x = v.x;
		this.y = v.y;
		this.z = v.z;
	}

	public void scale(int x){
		this.x += x;
		this.y += x;
		this.z += x;
	}

	public void mult(int x){
		this.x *= x;
		this.y *= x;
		this.z *= x;
	}

	public void add(Vector3 v){
		this.x += v.x;
		this.y += v.y;
		this.z += v.z;
	}

	public void sub(Vector3 v){
		this.x -= v.x;
		this.y -= v.y;
		this.z -= v.z;
	}
	public void add(Vector2 v){
		this.x += v.x;
		this.y += v.y;
	}

	public void sub(Vector2 v){
		this.x -= v.x;
		this.y -= v.y;
	}
	
	@Override
	public int getByteSize(){
		return 4*3;
	}
}
