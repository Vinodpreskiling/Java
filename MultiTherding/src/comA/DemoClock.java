package comA;

class DigitalClock extends Thread {

    @Override
    public void run() {
        int hours = 0, minutes = 0, seconds = 0;

        try {
            while (true) {

                // ✅ OVERRIDE previous time
                System.out.print("\r");
                System.out.printf("%02d:%02d:%02d", hours, minutes, seconds);
                System.out.flush();

                Thread.sleep(1000);

                seconds++;
                if (seconds == 60) {
                    seconds = 0;
                    minutes++;
                }
                if (minutes == 60) {
                    minutes = 0;
                    hours++;
                }
                if (hours == 24) {
                    hours = 0;
                }
            }
        } catch (InterruptedException e) {
            System.out.println("\nClock stopped");
        }
    }
}

public class DemoClock {
    public static void main(String[] args) {
        new DigitalClock().start();
    }
}