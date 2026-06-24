import java.util.Locale;
import java.util.concurrent.Callable;

public class Worker implements Callable<Long> {

    private long start;
    private long end;
    private long sum;

    public Worker(long start, long end) {
        this.start = start;
        this.end = end;
        this.sum = 0;
    }

    @Override
    public Long call() throws Exception {

        for (long i = start; i <= end; i++) {
            if (i % 2 == 0) {
                continue;
            }
            sum += i * i;
        }

        return sum;
    }
}
