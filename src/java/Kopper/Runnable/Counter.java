

package src.java.Kopper.Runnable;

public class Counter implements Runnable{
	public int i = 0;
	public int limit = 0;
	public Counter(int limit){
		this.limit = limit;
	}
	public Counter(int i, int limit){
		this.i = i;
		this.limit = limit;
	}
	public void run(){
		if(i+1 < limit){
			i+= 1;
		}else{
			i = 0;
		}
	}
}
