public class App {
    public static void main(String[] args) {
        final int THREAD_AMOUNT = 4;
        Long MAX = 2_000L;
        Long stepSize = MAX / THREAD_AMOUNT;
        Thread[] threads = new Thread[THREAD_AMOUNT];
        Worker[] workers = new Worker[THREAD_AMOUNT];
        Long primeSum = 0L;

        Long startTime = System.currentTimeMillis();

        for (int i = 0; i < THREAD_AMOUNT; i++) {

            Long startValue = stepSize * i;
            Long endValue = stepSize * (i + 1);

            workers[i] = new Worker(startValue, endValue);
            threads[i] = new Thread(workers[i]);
            threads[i].start();
        }

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        Long endTime = System.currentTimeMillis();

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            System.out.println("Primes: " + workers[i].primes.size());
            primeSum += workers[i].primes.size();
        }

        System.out.println("Sum of primes: " + primeSum);
        System.out.println("Duration: " + (endTime - startTime) + "ms");
    }
}
