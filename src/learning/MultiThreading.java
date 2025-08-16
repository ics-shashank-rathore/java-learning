package learning;

/**
 * Collection Safe in MultiThreading
 */
public class MultiThreading {

	
	public static void main(String[] args) {
		
		Mythread mythread = new Mythread();
		mythread.start();
		
		
		
	}
	
	
	
}


class Mythread extends Thread {
	
	Mythread(){
		System.out.println("Thread Invoke");
	}
	
	public void run() {
		
		System.out.println("Runiing");
		
	}
	
}