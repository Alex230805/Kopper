package src.java.Exceptions;

public class NoGraphicException extends Exception{
	public NoGraphicException(String msg){
		super("Load library error: "+msg);
	}
}
