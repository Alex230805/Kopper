
package src.java.Kopper;

public class CompCStruct{
	public long[] struct_adr;
	public int pos; // note: position is not a specified field here, the children classes can use it to store arbitrary informations 

	public CompCStruct(){}
	public int getByteSize(){
		return 0;
	}
}
