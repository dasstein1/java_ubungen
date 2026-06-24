import java.util.ArrayList;
import java.util.List;

public class Worker implements Runnable {

    private Long start;
    private Long end;
    public List<Long> primes =  new ArrayList<>();

    public Worker(Long start, Long end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (Long i = start; i < end; i++) {
            if (i % 2 == 0) {
                continue;
            }

            if (isPrime(i)) {
                primes.add(i);
            }
        }
    }

    public boolean isPrime(Long number) {
        for (Long i = 3L; i < number; i+=2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
