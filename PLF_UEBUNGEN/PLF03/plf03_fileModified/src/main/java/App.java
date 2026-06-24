import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;

public class App {
    public static void main(String[] args) {
        new Thread(()->{
            try {

                String fileName = "demo.txt";

                Path path = Paths.get(
                        System.getProperty("user.dir"),
                        "src",
                        "main",
                        "resources",
                        fileName
                );

                FileTime lastModifiedTime = Files.getLastModifiedTime(path);

                for (;;) {
                    FileTime current = Files.getLastModifiedTime(path);
                    if (!current.equals(lastModifiedTime)) {
                        System.out.println("File modified!");
                        lastModifiedTime = current;
                    }
                    Thread.sleep(2000);
                }
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
