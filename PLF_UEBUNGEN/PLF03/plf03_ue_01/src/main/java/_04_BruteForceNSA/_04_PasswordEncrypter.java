package _04_BruteForceNSA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class _04_PasswordEncrypter {

    public static void main(String[] args) {
        String fileName = "data.csv";
        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src",
                "main",
                "resources",
                fileName
        );

        long startTime = System.currentTimeMillis();

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;

            while((line = br.readLine()) != null) {
                String[] tokens = line.split(";");

                String firstName = tokens[0];
                String lastName = tokens[1];
                String hashed = tokens[2];
                String password = findPassword(firstName, lastName, hashed);

                if(password != null) {
                    System.out.println("Password found " + tokens[0] + ": " + password);
                } else {
                    System.out.println("Password not found for " + tokens[0] + " " + tokens[1]);
                }
            }
        } catch (IOException ioex) {
            ioex.printStackTrace();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Total time taken: " + (endTime - startTime) + " ms");
    }

    public static String findPassword(String firstName, String lastName, String hashed) throws NoSuchAlgorithmException {
        int numberOfThreads = 5;
        Thread[] threads = new Thread[numberOfThreads];
        _04_PasswordThread[] passwordThreads = new _04_PasswordThread[numberOfThreads];
        int totalCombinations = (int) Math.pow(26, 5);
        int chunkSize = totalCombinations / numberOfThreads;

        for (int i = 0; i < numberOfThreads; i++) {
            int start = i *  chunkSize;
            int end = (i == numberOfThreads - 1) ? totalCombinations - 1 : start + chunkSize - 1;
            passwordThreads[i] = new _04_PasswordThread(firstName, lastName, hashed, start, end);
            threads[i] = new Thread(passwordThreads[i]);
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        for (_04_PasswordThread passwordThread : passwordThreads) {
            if (!passwordThread.getFoundPasswords().isEmpty()) {
                return passwordThread.getFoundPasswords().get(0);
            }
        }
        return null;
    }

    public static String toMD5(String token) throws NoSuchAlgorithmException{
        MessageDigest md = MessageDigest.getInstance("MD5");
        return Base64.getEncoder().encodeToString(md.digest(token.getBytes()));
    }

}
