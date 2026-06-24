package _02_bruteForce;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class App {

    static void main() {
        App app = new App();
        String fileName = "data.csv";

        List<Person> persons = Reader.readPersonsFromFile(fileName);

        app.runAsThreadArray(persons);
    }

    public void runAsThreadArray(List<Person> persons) {
        final int THREADS = 4;
        Thread[] threads = new Thread[THREADS];

        for (int i = 0; i < persons.size() / THREADS; i+=THREADS) {
            for  (int j = 0; j < THREADS; j++) {
                Runnable runnable = new Worker(persons.get(i+j));
                threads[i] = new Thread(runnable);
            }

            for (int ii = 0; ii < THREADS; ii++) {
                threads[ii].start();
            }

            for (int ii = 0; ii < THREADS; ii++) {
                try {
                    threads[ii].join();
                } catch (InterruptedException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            System.out.println("First Person: " + persons.get(0));
        }
    }

    public void runAsExecutor(List<Person> persons) {
        ExecutorService executor = Executors.newCachedThreadPool();

        for (Person person : persons) {
            executor.execute(new Worker(person));
        }

        executor.shutdown();

        try {
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        }
        catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    public static String toMD5(String token) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        return Base64.getEncoder().encodeToString(
                messageDigest.digest(token.getBytes())
        );
    }
}
