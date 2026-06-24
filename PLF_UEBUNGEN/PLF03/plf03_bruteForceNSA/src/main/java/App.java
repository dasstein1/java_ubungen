import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class App {

    static void main() {
        App app = new App();

        List<Person> persons = Reader.readPersons("data.csv");
        System.out.println("Persons size: " + persons.size());
        Long startTime =  System.currentTimeMillis();

        // process
        // app.runAsProcess(persons);

        // threads
        // app.runAsThreadsArray(persons);

        // Executor
        app.runAsExecuterService(persons);
        Long endTime = System.currentTimeMillis();
        System.out.println("Total execution time: " + (endTime - startTime) + " ms");
        System.out.println("Person: " + persons.get(0));
    }

    public void runAsProcess(List<Person> persons) {
        for (int i = 0; i < persons.size(); i++) {
            Runnable runnable = new Worker(persons.get(i));
            runnable.run();
            System.out.println("Person: " + persons.get(i));
        }
    }

    public void runAsThreadsArray(List<Person> persons) {
        final int THREADS_AMOUNT = 4;
        Thread[] threads = new Thread[THREADS_AMOUNT];

        for (int i = 0; i < persons.size() / THREADS_AMOUNT; i+=THREADS_AMOUNT) {
            for (int j = 0; j < THREADS_AMOUNT; j++) {
                Runnable runnable = new Worker(persons.get(i + j));
                threads[j] = new Thread(runnable);
            }

            for (int j = 0; j < THREADS_AMOUNT; j++) {
                threads[j].start();
            }

            try {
                for (int j =  0; j < THREADS_AMOUNT; j++) {
                    threads[j].join();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void runAsExecuterService(List<Person> persons) {
        final int THREADS_AMOUNT = 4;

        ExecutorService executorService = Executors
        //        .newFixedThreadPool(THREADS_AMOUNT); 1. generate a pool of given threads (here 4)
                .newCachedThreadPool(); //generate as much Threads as possible

        for (Person person : persons) {
        //    executorService.execute(new Worker(person));
            executorService.submit(new Worker(person));
        }

        // verhindert das weitere Aufnehmen von Threads
        executorService.shutdown();

        try {
            executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static String toMD5(String token) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        return Base64.getEncoder().encodeToString(
                messageDigest.digest(token.getBytes())
        );
    }

}
