import javax.imageio.IIOException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class _02_App {
    static void main() throws InterruptedException {
        final int THREAD_AMOUNT = 4;
        Thread[] threads = new Thread[THREAD_AMOUNT];

        final String fileName = "_02_data.txt";
        List<Integer> list = new ArrayList<>();

        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src",
                "main",
                "resources",
                fileName
        );

        try {
            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {
                list.add(Integer.parseInt(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        int step = list.size() / THREAD_AMOUNT;

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            int startValue = i * step;
            int endValue = (i + 1) * step;
            threads[i] = new Thread(new _02_Worker(startValue, endValue, list));
        }

        for  (Thread thread : threads) {
            thread.start();
        }
        for  (Thread thread : threads) {
            thread.join();
        }
    }
}
