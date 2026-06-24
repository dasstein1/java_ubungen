package _01_Beginning;

public class _01_03_Process {

    static void main() {
        System.out.println("Process 01");

        Runnable job = new _01_02_Job("Job1");
        Runnable job2 = new _01_02_Job("Job2");

        Thread t1 = new Thread(job);
        Thread t2 = new Thread(job2);

        t1.start();
        t2.start();

        Thread t3 = new Thread(
                () -> {
                    for (int i = 0; i < 1_000_000; i++) {
                        System.out.println("Datumsjob: " + new java.util.Date());
                    }
                }
        );

        t3.start();

    }
}
