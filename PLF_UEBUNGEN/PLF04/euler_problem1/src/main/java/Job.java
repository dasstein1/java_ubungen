public class Job {
    public static void main(String[] args) {
        final int MAX = 1000;
        final int THREADS = 4;
        int sum = 0;
        int step = MAX / THREADS;

        Thread[] threads = new Thread[THREADS];
        Worker[] workers = new Worker[THREADS];

        for (int i = 0; i < THREADS; i++) {
            int start = i * step;
            int end = (i + 1) * step;
            workers[i] = new Worker(start, end);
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
        for (int i = 0; i < THREADS; i++) {
            for (int num : workers[i].getList()) {
                sum += num;
            }
        }
        System.out.println(sum);
    }
}
