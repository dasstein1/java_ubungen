package part_04;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.*;

public class Exercise {
    public static void main(String[] args) throws InterruptedException {

        final int MAX = 1_000_000_000;
        int thread = Runtime.getRuntime().availableProcessors();

        ExecutorService exec = Executors.newFixedThreadPool(thread);
        List<Callable<Integer>> tasks = new ArrayList<>();
        int step = MAX / thread;
        for (int i = 0; i < thread; i++) {
            int start = i * step;
            int end = start + step;

            tasks.add(new ZiffernThread(start+1, end));
        }

        List<Future<Integer>> futures = exec.invokeAll(tasks);

        futures.stream().forEach(f -> {
            try {
                System.out.println(f.get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        });

        exec.shutdown();
    }
}
