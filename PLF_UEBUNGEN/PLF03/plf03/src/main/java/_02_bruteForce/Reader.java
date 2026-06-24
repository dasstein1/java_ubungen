package _02_bruteForce;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Reader {
    public static List<Person> readPersonsFromFile(String fileName) {

        List<Person> persons = new ArrayList<>();

        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src",
                "main",
                "resources",
                fileName
        );

        try {
            List<String> lines = Files.readAllLines(path);

            lines.stream()
                    .map(line -> new Person(line))
                    .toList();
        }
        catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        return persons;
    }
}
