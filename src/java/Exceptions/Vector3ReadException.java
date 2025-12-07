package src.java.Exceptions;


public class Vector3ReadException extends Exception{
	public Vector3ReadException(String msg){
		super("Unable to read C like Three-Components Vector from memory due to: "+msg);
	}
}
