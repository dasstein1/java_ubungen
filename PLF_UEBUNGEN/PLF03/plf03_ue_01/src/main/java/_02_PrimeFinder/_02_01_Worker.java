package _02_PrimeFinder;

import java.util.ArrayList;
import java.util.List;

public class _02_01_Worker implements Runnable {

    private Long upperBound;
    private Long lowerBound;

    public List<Long> primes = new ArrayList<>();
    public int primeCounter;

    public _02_01_Worker(Long upperBound, Long lowerBound) {
        this.upperBound = upperBound;
        this.lowerBound = lowerBound;
    }

    public boolean isPrime(long value) {
        for (int i = 3; i < upperBound; i += 2) {
            if (value % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void run() {
        for (long i = lowerBound; i <= upperBound; i++) {
            if (i % 2 == 0) {
                continue;
            }
            if (isPrime(i)) {
                primes.add(i);
            }
        }
    }
}
