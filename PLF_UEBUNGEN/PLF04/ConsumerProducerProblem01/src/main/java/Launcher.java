import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Launcher {
    public void go() {
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        List<Callable<Long>> workers = new ArrayList<>();
        int steps = 400_000;

        for (int i = 0; i < 5; i++) {
            workers.add(new Worker(i*steps, steps-1));
        }

        try {
            List<Future<Long>> results = executorService.invokeAll(workers);

            BigInteger result = BigInteger.ZERO;
            for (Future<Long> future : results) {
                result = result.add(BigInteger.valueOf(future.resultNow()));
            }
            System.out.println("Result: " + result);
        } catch (InterruptedException ex) {
            System.out.println("Interrupted");
        }

        executorService.shutdown();
    }
}
