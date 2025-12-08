package src.java.Kopper.Math;
import src.java.Kopper.CompCStruct;

public class Vector2 extends CompCStruct{
	public float x;
	public float y;

	public Vector2(float x, float y){
		this.x = x;
		this.y = y;
	}

	public Vector2(){
		this.x = 0;
		this.y = 0;
	}

	public void scale(int x){
		this.x += x;
		this.y += x;
	}

	public void mult(int x){
		this.x *= x;
		this.y *= x;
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
		return 4*2;
	}
}
