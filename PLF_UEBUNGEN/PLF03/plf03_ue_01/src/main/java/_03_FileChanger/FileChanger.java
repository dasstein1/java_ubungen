package _03_FileChanger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;

public class FileChanger {
    static void main() {
        new Thread(
                () -> {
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
                                System.out.println("File modified: " + lastModified);
                                lastModified = next;
                            }

                            Thread.sleep(2000);
                        }

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        ).start();
    }
}
