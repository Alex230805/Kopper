package src.java.Kopper.Math;


import src.java.Kopper.*;

public class Matrix extends CompCStruct{
    public float m0, m4, m8, m12;
    public float m1, m5, m9, m13;
    public float m2, m6, m10, m14;
    public float m3, m7, m11, m15;

	public Matrix(float[] array_0, float[] array_1, float[] array_2, float[] array_3){
		this.m0 = array_0[0];
		this.m1 = array_0[1];
		this.m2 = array_0[2];
		this.m3 = array_0[3];
		this.m4 = array_1[0];
		this.m5 = array_1[1];
		this.m6 = array_1[2];
		this.m7 = array_1[3];
		this.m8 =  array_2[0];
		this.m9 =  array_2[1];
		this.m10 = array_2[2];
		this.m11 = array_2[3];
		this.m12 = array_3[0];
		this.m13 = array_3[1];
		this.m14 = array_3[2];
		this.m15 = array_3[3];
	}

	public Matrix(float m0, float m1, float m2, float m3, float m4, float m5, float m6, float m7, float m8, float m9, float m10, float m11, float m12, float m13, float m14, float m15){
		this.m0 = m0; 
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		this.m4 = m4;
		this.m5 = m5;
		this.m6 = m6;
		this.m7 = m7;
		this.m8 = m8;
		this.m9 = m9;
		this.m10 = m10;
		this.m11 = m11;
		this.m12 = m12;
		this.m13 = m13;
		this.m14 = m14;
		this.m15 = m15;
	}

	@Override
	public int getByteSize(){
		return (4*4)*4;
	}
}
