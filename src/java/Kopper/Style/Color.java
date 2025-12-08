package src.java.Kopper.Style;
import src.java.Kopper.CompCStruct;

public class Color extends CompCStruct{
	public byte r;
	public byte g;
	public byte b;
	public byte a;

	public Color(int r, int g, int b){
		this.r = (byte)r;
		this.g = (byte)g;
		this.b = (byte)b;
		this.a = (byte)0xFF;
	}
	public Color(int r, int g, int b, int a){
		this.r = (byte)r;
		this.g = (byte)g;
		this.b = (byte)b;
		this.a = (byte)a;
	}

	public Color(int[] color){
		this.r = (byte)color[0];
		this.g = (byte)color[1];
		this.b = (byte)color[2];
		this.a = (byte)color[3];
	}

	public Color(Color c){
		this.r = c.r;
		this.g = c.g;
		this.b = c.b;
		this.a = c.a;
	}

	@Override
	public int getByteSize(){
		return 4;
	}
}
