package src.java.Kopper.Model;

import src.java.Kopper.*;

public class Model extends CompCStruct{
    //Matrix transform;       // Local transform matrix
    int meshCount;          // Number of meshes
    int materialCount;      // Number of materials
    long meshes;            // pointer to Mesh array
    long materials;			// pointer to Material array
    long gmeshMaterial;     // pointer to int mesh material number

    int boneCount;          // Number of bones
	long bones;				// ptr for bones information
    long bindPose;			// pointer to transform, bones base transformation (pose)
	

	@Override
	public int getByteSize(){
		// return 4*3 + 8*5 + transform.getByteSize();
		return -1;
	}
}
