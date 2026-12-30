
package Test;

public class check extends Thread {

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println("Thread finished");
    }

    public static void main(String[] args) {
        Thread t1 = new check();

        t1.start();
        
        // Main is sleeping
        try {
        	Thread.sleep(2000);
        }catch(InterruptedException e) {
        	System.out.println(e);
        }
        System.out.println("Main Finished");
    }
}
