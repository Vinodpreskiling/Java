package comA;
class C implements Runnable {
    public void run() {
        try {
            for (int i = 1; i < 10; i++) {
                System.out.println("I " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
           
        }
    }
}

class D implements Runnable {
    public void run() {
        try {
            for (int j = 1; j < 10; j++) {
                System.out.println("    j " + j);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
           
        }
    }
}

public class Demo2 {

    public static void main(String[] args) {
        C c = new C();
        D b = new D();
        Thread t1 = new Thread(c);
        Thread t2 = new Thread(b);
        t1.start();
        t2.start();
    }
}