package _03_PrimeFinder;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class _03_01_PrimeFinder {

    public static boolean isPrime(Long number) {


        for (Long i = 3L; i*i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Long start = 3L;
        Long end = 100_000_000L;

        List<Long> primes = new ArrayList<>();
        primes.add(2L);
        Long startTime = System.currentTimeMillis();

        for(Long i = start; i < end; i+=2){


            if(isPrime(i)){
                primes.add(i);
            }

        }

        long endTime = System.currentTimeMillis();

        System.out.println("Duration: " + (endTime - startTime) + "ms");

        System.out.println("5. prime: " + primes.get(4));
    }
}
