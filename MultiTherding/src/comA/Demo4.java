package comA;
class Room extends Thread{
	public  synchronized void  run() {
		for(int i=0;i<=5;i++) {
		try {
			System.out.println(Thread.currentThread().getName()+" :"+i);
			Thread.sleep(1000);
		}
		catch(Exception e) {
			
		}
		}
	}
}
public class Demo4 {

	public static void main(String[] args) {
	Room R=new Room();
	Thread t1=new Thread(R);
	Thread t2=new Thread(R);
	t1.start();
	t2.start();
	t1.setName("vinod");
	t2.setName("ravi");
		

	}

}
