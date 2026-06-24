public class App {
    public static void main(String[] args) {
        final Long start = 3L;
        final Long end = 4_000_000L;
        final int THREADS = 1;
        Worker[] workers = new Worker[THREADS];
        Thread[] threads = new Thread[THREADS];

        for (int i = 0; i < THREADS; i++) {
            Long endOfThread = end / THREADS;
            workers[i] = new Worker(start, endOfThread);
            threads[i] = new Thread(workers[i]);
        }

        for (int i = 0; i < THREADS; i++) {
            threads[i].start();
        }

        for (int i = 0; i < THREADS; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        Long sum = 0L;
        for (int i = 0; i < THREADS; i++) {
            for (Long number : workers[i].getList()) {
                sum += number;
            }
        }
        System.out.println(sum);
    }
}
