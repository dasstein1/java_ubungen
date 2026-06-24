package _01_PrimeFinder;

public class App {
    static void main() {

        final int MAX = 2_000;
        App app = new App();

        app.runAsThreadArray(MAX);
    }

    public void runAsThreadArray(int MAX) {
        final int THREAD_AMOUNT = 4;
        int stepSize = MAX / THREAD_AMOUNT;
        Thread[] threads = new Thread[THREAD_AMOUNT];
        Worker[] workers = new Worker[THREAD_AMOUNT];

        for ( int i = 0; i < THREAD_AMOUNT; i++ ) {

            int start = i * stepSize;
            int end = (i + 1) * stepSize;

            workers[i] = new Worker(start, end);
            threads[i] = new Thread(workers[i]);
        }

        for ( int i = 0; i < THREAD_AMOUNT; i++ ) {
            threads[i].start();
        }

        for ( int i = 0; i < THREAD_AMOUNT; i++ ) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int sum = 0;

        for ( int i = 0; i < THREAD_AMOUNT; i++ ) {
            System.out.println("Primes: " + workers[i].primesCounter);
            sum += workers[i].primesCounter;
        }

        System.out.println("Sum: " + sum);
    }
}
