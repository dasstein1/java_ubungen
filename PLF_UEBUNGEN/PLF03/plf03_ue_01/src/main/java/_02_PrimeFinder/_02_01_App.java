package _02_PrimeFinder;

public class _02_01_App {
    static void main() {


        Long start = 3L;
        Long end = 2_000_000L;

        final int THREAD_AMOUNT = 4;

        Long threadSize = (end - start) / THREAD_AMOUNT;

        _02_01_Worker[] workers = new _02_01_Worker[THREAD_AMOUNT];
        Thread[] threads = new Thread[THREAD_AMOUNT];

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            long startValue = start + threadSize * i;
            long endValue = start + threadSize * (i + 1);
            workers[i] = new _02_01_Worker(startValue, endValue);
            threads[i] = new Thread(workers[i]);
        }

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            threads[i].start();
        }
        Long startTime = System.currentTimeMillis();
        for (int i = 0; i < THREAD_AMOUNT; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        Long endTime = System.currentTimeMillis();
        Long totalTime = endTime - startTime;
        System.out.println("Total time : " + totalTime);

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            System.out.println("Primescounter: " + workers[i].primes.size());
        }
    }
}
