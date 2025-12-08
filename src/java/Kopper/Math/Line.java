package src.java.Kopper.Math;

import src.java.Kopper.*;
import java.lang.Math;
import src.java.Kopper.CompCStruct;

public class Line extends CompCStruct{
	Vector3 org = new Vector3();
	Vector3 end = new Vector3();


	public Line(Vector3 org, Vector3 end){
		this.org.x = org.x;
		this.org.y = org.y;
		this.org.z = org.z;
		
		this.end.x = end.x;
		this.end.y = end.y;
		this.end.z = end.z;
	}

	public Line(Vector2 org, Vector2 end){
		this.org.x = org.x;
		this.org.y = org.y;
		this.org.z = 0;
		
		this.end.x = end.x;
		this.end.y = end.y;
		this.end.z = 0;
	}

	public Line(int x1, int y1, int x2, int y2){
		this.org = new Vector3(x1,y1);
		this.end = new Vector3(x2,y2);
	}

	public Line(int length, int deg){
		this.end = new Vector3((float)Math.cos(deg * Math.PI/180)*(float)length, (float)Math.sin(deg *(Math.PI/180))*(float)length);
	}

	@Override
	public int getByteSize(){
		return org.getByteSize() + end.getByteSize();
	}
}
