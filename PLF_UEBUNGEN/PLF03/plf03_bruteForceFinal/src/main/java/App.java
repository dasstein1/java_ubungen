import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class App {

    static void main(String[] args) {
        App app = new App();
        List<Person> persons = new ArrayList<>();

        app.runAsThreads(persons);
    }

    public void runAsThreads(List<Person> personList) {
        final int THREADS = 4;

        Thread[] threads = new Thread[THREADS];
        Worker[] workers = new Worker[THREADS];

        for (int i = 0; i < personList.size() / THREADS; i+=THREADS) {
            for (int j = 0; j < THREADS; j++) {
                Runnable runnable = new Worker(personList.get(i+j));
                threads[i] = new Thread(runnable);
            }

            for (int j = 0; j < THREADS; j++) {
                threads[i].start();
            }

            for (int j = 0; j < THREADS; j++) {
                try {
                    threads[j].join();
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void runAsExecutor(List<Person> personList) {
        ExecutorService executor = Executors.newCachedThreadPool();

        for (Person person : personList) {
            executor.submit(new Worker(person));
        }

        executor.shutdown();

        try {
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        }
        catch (InterruptedException e) {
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
