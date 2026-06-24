public class _01_SyncExample {

    public static StringBuilder sb = new StringBuilder();

    public static void demo1() {
        StringBuilder sb = new StringBuilder();

        Runnable runnable = () -> {
            for  (int i = 0; i < 100_000; i++) {
                sb.append(Thread.currentThread().getName());
                try {
                    Thread.sleep(1);
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread t1 = new Thread(runnable, "Norbert"); //set name
        Thread t2 = new Thread(runnable, "Albert"); //set name

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(sb.toString());
    }

    public static void demo2() {
        Object monitor = new Object(); // egal, welcher ObjektTyp

        Runnable runnable = () -> {
            for  (int i = 0; i < 100_000; i++) {
                synchronized (monitor) {
                    sb.append(Thread.currentThread().getName()); // this block is a critical section
                }
            }
        };

        Thread t1 = new Thread(runnable, "Norbert"); //set name
        Thread t2 = new Thread(runnable, "Albert"); //set name

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(sb.toString());
    }

    public synchronized void demo3() {

        Runnable runnable = () -> {
            for  (int i = 0; i < 100_000; i++) {
                writeToStungBuilder(Thread.currentThread().getName());
            }
        };

        Thread t1 = new Thread(runnable, "Norbert"); //set name
        Thread t2 = new Thread(runnable, "Albert"); //set name

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(sb.toString());
    }

    public synchronized void writeToStungBuilder(String value) {
        sb.append(value);
    }

    public static void main(String[] args) {
        _01_SyncExample demo3 = new _01_SyncExample();
        demo3.demo3();
    }
}
