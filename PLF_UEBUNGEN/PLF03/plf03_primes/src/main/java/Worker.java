import java.util.ArrayList;
import java.util.List;

public class Worker implements Runnable {

    private Long start;
    private Long end;
    public List<Long> foundPrimes = new ArrayList<>();
    private int counter = 0;

    public Worker(Long start, Long end) {
        this.start = start;
        this.end = end;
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
        for (Long i = start; i < end; i++) {

            if (i % 2 == 0) {
                continue;
            }

            if (isPrime(i)) {
                foundPrimes.add(i);
                counter++;
            }
        }
    }
}
