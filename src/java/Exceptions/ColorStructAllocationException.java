
package src.java.Exceptions;

public class ColorStructAllocationException extends Exception{
	public ColorStructAllocationException(String msg){
		super("Unable to allocate C like color struct due to: "+ msg);
	}
}

