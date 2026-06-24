import java.io.IOException;

public class App {
    static void main() {

        Long start = 3L;
        Long end = 200_000L;

        final int THREAD_AMOUNT = 4;
        Long stepSize = end /  THREAD_AMOUNT;
        Worker[] workers = new Worker[THREAD_AMOUNT];
        Thread[] threads = new Thread[THREAD_AMOUNT];

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            long startValue = start + stepSize * i;
            long endValue = start + stepSize * (i + 1);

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
                throw new RuntimeException(e);
            }
        }

        Long sumPrimes = 0L;

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            System.out.println("Primes: " + workers[i].getPrimes().size());
            sumPrimes += workers[i].getPrimes().size();
        }

        System.out.println("Sum Primes: " + sumPrimes);

    }
}
