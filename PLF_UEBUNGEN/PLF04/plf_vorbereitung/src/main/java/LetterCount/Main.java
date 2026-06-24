package LetterCount;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

public class Main {

    private static final int NUM_THREADS = 8;
    private static final List<String> words = new ArrayList<>();

    public static void main(String[] args) {
        Main main = new Main();
        main.readWords();

        ExecutorService pool = Executors.newFixedThreadPool(NUM_THREADS);
        List<Callable<Map<Character, Integer>>> tasks = new ArrayList<>();
        int totalWords = words.size();
        int size = totalWords / NUM_THREADS;

        for (int i = 0; i < NUM_THREADS; i++) {
            int start = i*size;
            int end = (i+1)*size;

            List<String> subList = words.subList(start, end);

            tasks.add(new WordTask(subList));
        }

        Map<Character, Integer> finalMap = new HashMap<>();

        try {
            List<Future<Map<Character, Integer>>> results = pool.invokeAll(tasks);

            for (Future<Map<Character, Integer>> result : results) {
                Map<Character, Integer> taskResult = result.get();
                taskResult.forEach((key, value) -> finalMap.merge(key, value, Integer::sum));
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        System.out.println(finalMap);

        pool.shutdown();
    }

    private void readWords () {

        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src",
                "main",
                "resources",
                "words.txt"
        );

        try {
            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {
                words.add(line);
            }

        } catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
