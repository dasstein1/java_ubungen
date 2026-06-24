import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Launcher {

    public List<String> names = new ArrayList<>();
    public List<String> namesFinal = new ArrayList<>();
    private InputStream is;

    public Launcher() {
       init();
       runThreads(namesFinal);
    }

    public void init() {
        is = Launcher.class.getClassLoader().getResourceAsStream("names.txt");

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = br.readLine()) != null) {
                names = Arrays.stream(line.split(",")).toList();

                for (String name : names) {
                    namesFinal.add(name.replaceAll("\"", ""));
                }
                namesFinal.sort(Comparator.naturalOrder());
                System.out.println(namesFinal);
                System.out.println("-------------------------------");
            }
        } catch (IOException ex) {
            System.out.println("Error loading names.txt file");
        }

        System.out.println("Size of names: " + namesFinal.size());
    }



    public void runThreads(List<String> namesFinal) {
        final int THREADS = 1;
        Thread[] threads = new Thread[THREADS];
        Worker[] workers = new Worker[THREADS];
        int stepSize = namesFinal.size() / THREADS;
        for (int i = 0; i < THREADS; i++) {
            int start = i * stepSize;
            int end = (i + 1) * stepSize;
            System.out.println(i + " - " + start + " - " + end);
            workers[i] = new Worker(start, end, namesFinal);
            threads[i] = new Thread(workers[i]);
        }

        for (int i = 0; i < THREADS; i++) {
            threads[i].start();
        }

        int sumOfScores = 0;

        for (int i = 0; i < THREADS; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            sumOfScores = workers[i].sumOfNameScores;
        }


        System.out.println("Sum of Scores: " + sumOfScores);
    }

}
