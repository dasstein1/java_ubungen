package _05_uebung01;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class namesProcess {
    static void main() {

        String fileName = "names.txt";
        List<String> lines = new ArrayList<>();

        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src",
                "main",
                "resources",
                fileName
        );

        try(BufferedReader br = Files.newBufferedReader(path)) {

            String line;

            while ((line = br.readLine()) != null) {
                lines.add(line);
                checkLength(lines);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> checkLength(List<String> lines) {

        final int THREAD_AMOUNT = 4;
        int chunkSize = lines.size() / THREAD_AMOUNT;
        List<String> result = new ArrayList<>();

        System.out.println("Chunk size: " + chunkSize);

        return result;
    }
}
