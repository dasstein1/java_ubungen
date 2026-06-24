public class App {
    public static void main(String[] args) {

        Long start = 3L;
        Long end = 2_000_000L;

        final int THREAD_AMOUNT = 4;
        Long stepSize = (end - start) / THREAD_AMOUNT;
        Worker[] workers = new Worker[THREAD_AMOUNT];
        Thread[] threads = new Thread[THREAD_AMOUNT];

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            Long startValue = start + stepSize * i;
            Long endValue = start + stepSize * (i + 1);
    
            workers[i] = new Worker(startValue, endValue);
            threads[i] = new Thread(workers[i]);
        }

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            threads[i].start();
        }

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        Long sumPrimes = 0L;
        for (int i = 0; i < THREAD_AMOUNT; i++) {
            System.out.println("Primes: " + workers[i].foundPrimes.size());
            sumPrimes += workers[i].foundPrimes.size();
        }

        System.out.println("Sum Primes: " + sumPrimes);

    }
}
