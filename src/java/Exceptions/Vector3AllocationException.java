package src.java.Exceptions;

public class Vector3AllocationException extends Exception{
	public Vector3AllocationException(String msg){
		super("Unable to allocate C like Three-Components Vector due to: "+msg);
	}
}
