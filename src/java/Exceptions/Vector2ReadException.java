package src.java.Exceptions;


public class Vector2ReadException extends Exception{
	public Vector2ReadException(String msg){
		super("Unable to read C like Two-Components Vector from memory due to: "+msg);
	}
}
