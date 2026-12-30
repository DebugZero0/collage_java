package Test;

public class start {

	public static void main(String[] args) {
		Thread t1=new Thread(()->{
			for(int i=0;i<=5;i++) {
				try {
					System.out.print(i+" ");
					Thread.sleep(1000);
				}catch(Exception e) {
					
				}
			}
		});
		
		Thread t2=new Thread(()->{

			for(int i=0;i<=5;i++) {
				try {
					char ch=(char)(i+'a');
					System.out.print(ch);
					Thread.sleep(1000);
				}catch(Exception e) {
					
				}
			}
		});
		
		t1.start();
		t2.start();
		
		
	}

}
