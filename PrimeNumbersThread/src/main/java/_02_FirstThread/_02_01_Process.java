package _02_FirstThread;

public class _02_01_Process {
    public static void main(String[] args) {
        //this is my process
        System.out.println("This Process");

        //What we need
        // * Thread
        // * Job

        //JOB
        Runnable runnable = new _02_01_Job(" Job1");
        Runnable runnable2 = new _02_01_Job(" Job2");

        // THREAD
        Thread thread = new Thread(runnable);
        Thread thread2 = new Thread(runnable2);

        // LETS GO AND START
        thread.start(); // non blocking
        thread2.start();

        // some other methodes to combine
        Thread thread3 = new Thread(
                () -> {
                    // JOB
                    for(int i =0; i < 1_000_000_000; i++){
                        System.out.println("DatumsJob: " + new java.util.Date());
                    }
                }
        );

        thread3.start();

        //anonym
        new Thread(
                () -> {
                    for(;;){
                        System.out.println("Hello from the other side");
                    }
                }
        ).start();
    }
}
