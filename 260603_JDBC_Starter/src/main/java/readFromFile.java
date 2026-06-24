import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class readFromFile {
    public static List<Student> readFromFile(String fileName) {
        List<Student> students = new ArrayList<>();

        Path path = Path.of(
                System.getProperty("user.dir"),
                "src\\main\\",
                "resources",
                fileName
        );

        try {
            List<String> lines = Files.readAllLines(path);
            students = lines.stream()
                    .skip(1)
                    .map(line -> {
                        String[] split = line.split(";");
                        return new Student(split[0], split[1]);
                    })
                    .toList();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return students;
    }
}
