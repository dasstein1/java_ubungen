import java.util.ArrayList;
import java.util.List;

public class Worker implements Runnable {

    private final Long start;
    private final Long end;
    public final List<Long> primes = new ArrayList<>();

    public Worker(Long start, Long end) {
        this.start = start;
        this.end = end;
    }

    public List<Long> getPrimes() {
        return primes;
    }

    public boolean isPrime(Long number) {
        for (Long i = 2L; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void run() {
        for (Long i = start; i <= end; i+=2) {
            if (i % 2 == 0) {
                continue;
            }

            if (isPrime(i)) {
                primes.add(i);
            }
        }
    }
}
