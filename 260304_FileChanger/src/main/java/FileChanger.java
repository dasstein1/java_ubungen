import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;

public class FileChanger {

    /*
    your turn:
    Write a programm, which monitors the status of a file.
    If the file is modified, print out some kind of message.
    The file is located in ressources and named demo.txt.
     */

    public static void main(String[] args) {
        new Thread(() -> {
            try {
                String fileName = "demo.txt";
                Path path = Path.of(
                        System.getProperty("user.dir"),
                        "src",
                        "main",
                        "resources",
                        fileName
                );

                FileTime lastModified = Files.getLastModifiedTime(path);

                for (;;) {
                    FileTime next = Files.getLastModifiedTime(path);
                    if (!lastModified.equals(next)) {
                        System.out.println("FIle modified");
                        lastModified = next;
                    }
                    Thread.sleep(500);
                }
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
}
