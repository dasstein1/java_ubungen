import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class _02_PasswordEncrypter {

    public static void main(String[] args) {
        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src", "main", "resources", "data.csv"
        );
        long startTime = System.currentTimeMillis();
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split(";");
                if (tokens.length < 4) {
                    System.out.println("Ungültige Zeile: " + line);
                    continue;
                }
                String firstName = tokens[1].trim();
                String lastName = tokens[2].trim();
                String targetHash = tokens[3].trim();
                String password = findPassword(firstName, lastName, targetHash);
                if (password != null) {
                    System.out.println("Passwort gefunden " + tokens[0] + ": " + password);
                } else {
                    System.out.println("Kein Passwort gefunden für: " + firstName + " " + lastName);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (NoSuchAlgorithmException e) {
            System.err.println("MD5 not supported: " + e.getMessage());
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Duration: " + (endTime - startTime) + "ms");
    }

    public static String findPassword(String firstName, String lastName, String targetHash) throws NoSuchAlgorithmException {
        int numThreads = 5;
        Thread[] threads = new Thread[numThreads];
        PasswordThread[] passwordThreads = new PasswordThread[numThreads];
        int totalCombinations = (int) Math.pow(26, 5);
        int chunkSize = totalCombinations / numThreads;

        for (int i = 0; i < numThreads; i++) {
            int start = i * chunkSize;
            int end = (i == numThreads - 1) ? totalCombinations - 1 : start + chunkSize - 1;
            passwordThreads[i] = new PasswordThread(firstName, lastName, targetHash, start, end);
            threads[i] = new Thread(passwordThreads[i]);
            threads[i].start();
        }

        // Auf alle Threads warten
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Ergebnisse sammeln
        for (PasswordThread thread : passwordThreads) {
            if (!thread.getFoundPasswords().isEmpty()) {
                return thread.getFoundPasswords().get(0);
            }
        }
        return null;
    }

    public static String toMD5(String token) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        return Base64.getEncoder().encodeToString(
                messageDigest.digest(token.getBytes())
        );
    }
}
