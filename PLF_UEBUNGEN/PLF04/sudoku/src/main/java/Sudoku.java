import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Sudoku {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Queue queue = new Queue(10);
        ExecutorService pool = Executors.newFixedThreadPool(10);

        List<Future<Integer>> results = new ArrayList<>();

        new Thread(new SudokuProducer(queue)).start();

        for (int i = 0; i < 50; i++) {
            int[][] grid = queue.take();
            results.add(pool.submit(new SudokuWorker(grid)));
        }

        long totalSum = 0;
        for (Future<Integer> result : results) {
            totalSum += result.get();
        }

        System.out.println(totalSum);

        pool.shutdown();
    }
}
