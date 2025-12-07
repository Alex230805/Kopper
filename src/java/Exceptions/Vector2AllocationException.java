
package src.java.Exceptions;

public class Vector2AllocationException extends Exception{
	public Vector2AllocationException(String msg){
		super("Unable to allocate C like Two-Components Vector due to: "+msg);
	}
}
