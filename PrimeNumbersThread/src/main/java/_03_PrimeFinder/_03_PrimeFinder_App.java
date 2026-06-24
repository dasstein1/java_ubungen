package _03_PrimeFinder;

public class _03_PrimeFinder_App {
    public static void main(String[] args) {
        Long start = 3L;
        Long end = 2_000L;

        final int THREAD_AMOUNT = 4;
        Long stepSize = (end - start) / THREAD_AMOUNT;
        _03_PrimeFinder_Worker[] workers = new _03_PrimeFinder_Worker[THREAD_AMOUNT];
        Thread[] threads = new Thread[THREAD_AMOUNT];

        for(int i = 0; i < THREAD_AMOUNT; i++){
            Long startValue = start + stepSize * i; //+1
            Long endValue = start + stepSize * (i + 1);

            workers[i] = new _03_PrimeFinder_Worker(startValue, endValue);
            threads[i] = new Thread(workers[i]);
        }

        //starts all threads one after one
        for(int i = 0; i < THREAD_AMOUNT; i++){
            threads[i].start();
        }

        Long startTime = System.currentTimeMillis();

        for(int i = 0; i < THREAD_AMOUNT; i++){
            try {
                threads[i].join();
            } catch (InterruptedException e) {}
        }

        Long duration = System.currentTimeMillis() - startTime;

        Long sumPrimes = 0L;
        for(int i = 0; i < THREAD_AMOUNT; i++){
            System.out.println("Primes: " + workers[i].primes.size());;
            sumPrimes += workers[i].primes.size();
        }

        System.out.println("Sum Duration: " + duration);
        System.out.println("Sum Primes: " + sumPrimes);

        System.out.println("Bye, bye, ...");



    }
}
