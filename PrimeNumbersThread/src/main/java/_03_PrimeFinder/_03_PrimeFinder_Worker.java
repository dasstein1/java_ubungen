package _03_PrimeFinder;

import java.util.ArrayList;
import java.util.List;

public class _03_PrimeFinder_Worker implements Runnable {
    private Long lowerLimit;
    private Long upperLimit;

    public List<Long> primes = new ArrayList<>();
    private int counter;

    public _03_PrimeFinder_Worker(Long lowerLimit, Long upperLimit) {
        this.lowerLimit = lowerLimit;
        this.upperLimit = upperLimit;

    }

    public _03_PrimeFinder_Worker(int lowerLimit, int upperLimit) {
        this(Integer.valueOf(lowerLimit).longValue(), Integer.valueOf(upperLimit).longValue());
    }

    public static boolean isPrime(Long number) {

        for (Long i = 2L; i*i <= number; i++) {

            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    @Override
    public void run() {

        for(Long i = lowerLimit; i < upperLimit; i++){
            if(i % 2 == 0){
                continue;
            }
            if(isPrime(i)){
                primes.add(i);
                counter++;
            }
        }

    }
}
