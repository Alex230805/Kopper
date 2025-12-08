package src.java.Kopper.Camera;

import src.java.Kopper.*;
import src.java.Kopper.Math.*;

public class Camera3D extends CompCStruct{
	public Vector3 position = null;
	public Vector3 target  = null;
	public Vector3 up = null;
	public float fov = 0;
	public int projection;

	public Camera3D(Vector3 pos, Vector3 target, Vector3 up, float fov, int proj){
		this.position = new Vector3(pos);
		this.target = new Vector3(target);
		this.up = new Vector3(up);
		this.fov = fov;
		this.projection = proj;
	}

	public Camera3D(float[] pos, float[] target, float[] up, float fov, int proj){
		this.position = new Vector3(pos[0], pos[1], pos[2]);
		this.target = new Vector3(target[0], target[1], target[2]);
		this.up = new Vector3(up[0], up[1], up[2]);
		this.fov = fov;
		this.projection = proj;
	}

	

	@Override
	public int getByteSize(){
		return position.getByteSize()*3 + 8;
	}
}
