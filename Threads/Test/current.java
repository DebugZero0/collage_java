package Test;

class Task extends Thread{
	public void run() {
		Thread curr=Thread.currentThread();
		System.out.println("Name: "+curr.getName());
	}
}
public class current {

	public static void main(String[] args) {
		Task t1=new Task();
		Task t2=new Task();
		
		t1.setName("Worker 1");
		t2.setName("Worker 2");
		
		t1.start();
		t2.start();

		
		System.out.println(Thread.currentThread().getName());
	}

}
