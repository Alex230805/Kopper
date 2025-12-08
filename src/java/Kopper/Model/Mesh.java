package src.java.Kopper.Model;

import src.java.Kopper.*;

// note about this structure:
//
//	This is an implementation of the current mesh structure is intended to be mapped from C to Java,
//	for now is not something created for manual usage on the Java side.
//	This might change in future releases of implementation, but for now this is just a way to comunicate 
//	with the compatible C function.
//


public class Mesh extends CompCStruct{

    public int vertexCount;		
    public int triangleCount;

    // Vertex attributes data
    public long vertices;         // float pointer
    public long texcoords;        // float pointer
	public long texcoords2;       // float pointer
    public long normals;          // float pointer
    public long tangents;		 // float pointer 
    public long colors;			 // char pointer
    public long indices;		 // pointer

    // Animation vertex data
    public long animVertices;    // float pointer 
    public long animNormals;     // float pointer 
	public long boneIds;		 // char pointer 
    public long boneWeights;     // float pointer 
    public long boneMatrices;	 // Matrix pointer 
    public int boneCount;

    // OpenGL identifiers
    public int vaoId;
    public long vboId;			 // int pointer

	public Mesh(){}

	@Override
	public int getByteSize(){
		return (8*13) + (4*4); // this is based on the size of each compatible pointer, this is valid only if we assume we're working with 64 bit machines
	}
}
