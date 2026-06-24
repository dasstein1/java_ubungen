package _01_PrimeFinder;

import java.util.ArrayList;
import java.util.List;

public class Worker implements Runnable {

    private final int lowerLimit;
    private final int upperLimit;
    public List<Integer> primes = new ArrayList<>();
    public int primesCounter = 0;

    public Worker(int lowerLimit, int upperLimit) {
        this.lowerLimit = lowerLimit;
        this.upperLimit = upperLimit;
    }

    public boolean isPrime(int number) {
        for (int i = 3; i < number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void run() {
        for (int i = this.lowerLimit; i <= this.upperLimit; i++) {
            if (i % 2 == 0) {
                continue;
            }

            if (isPrime(i)) {
                primes.add(i);
                primesCounter++;
            }
        }
    }
}
