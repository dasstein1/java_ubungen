import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

//31355419499904500

public class App {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        final int THREAD_AMOUNT = 4;
        final long MAX = 423_000;
        long step = MAX / THREAD_AMOUNT;
        long start = 1;
        ExecutorService executor = Executors.newFixedThreadPool(THREAD_AMOUNT);

        List<Future<Long>> futures = new ArrayList<>();

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            long end;

            if (i == THREAD_AMOUNT - 1) {
                end = MAX;
            }
            else {
                end = start + step - 1;
            }

            Callable<Long> worker = new Worker(start, end);
            Future<Long> future = executor.submit(worker);
            futures.add(future);
            start = end + 1;
        }

        long totalSum = 0;

        for (Future<Long> future : futures) {
            totalSum += future.get();
        }

        executor.shutdown();
        System.out.println(totalSum);
    }
}
