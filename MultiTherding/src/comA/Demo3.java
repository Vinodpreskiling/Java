package comA;
 
class Car extends Thread {
    public void run() {
        for (int i = 0; i <= 25; i++) {
            try {
                if (Thread.currentThread().getName().equals("BMW")) {
                    System.out.println(Thread.currentThread().getName() + " : " + i);
                }
                if (Thread.currentThread().getName().equals("BENZ")) {
                    System.out.println("    " + Thread.currentThread().getName() + " : " + i);
                }
                Thread.sleep(1000);
            } catch (Exception e) {
               
            }
        }
    }
}
 
public class Demo3 {
    @SuppressWarnings("removal")
	public static void main(String[] args) {
        Car c = new Car();
        Thread t1 = new Thread(c);
        Thread t2 = new Thread(c);
        t1.start();
        t2.start();
        t1.setName("BMW");
        t2.setName("BENZ");
        
        
        
        for (int k = 0; k <= 25; k++) {
            try {
                System.out.println("K :" + k);
                Thread.sleep(1000);
                
                if (k == 10) {  
                    t1.suspend(); // BMW thread suspended
                    System.out.println("BMW suspended at K=10");
                }
                
              
            } catch (Exception e) {
                System.out.println("Exception in main: " + e);
            }
        }
    }
}