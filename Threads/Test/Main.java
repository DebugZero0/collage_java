package Test;

class Main {
    static class Shared {
        boolean aTurn = true;

        synchronized void printA() {
            while (!aTurn) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.println("A is running");

            try {
                Thread.sleep(1000); // A sleeps for 1 second
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            aTurn = false;
            notifyAll();
        }

        synchronized void printB() {
            while (aTurn) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.println("B is running");

            try {
                Thread.sleep(1000); // B sleeps for 1 second
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            aTurn = true;
            notifyAll();
        }
    }

    public static void main(String[] args) {
        Shared s = new Shared();

        Thread a = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                s.printA();
            }
        });

        Thread b = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                s.printB();
            }
        });

        a.start();
        b.start();
    }
}