import java.io.IOException;

public class Race {

    public static boolean isStickReady = false;
    public static boolean isSecondRunnerFinished = false;

    static void main() throws IOException, InterruptedException {

        new Thread(() -> {
            System.out.println("Läufer 1 lauf los!");
            try{
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
            isStickReady = true;
            System.out.println("Läufer 1 übergibt den Stab!");
        }).start();

        new Thread(() -> {
            while (!isStickReady){
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            isSecondRunnerFinished = true;
            System.out.println("Läufer 2 ist am Ziel!");
        }).start();

        new Thread(() -> {
            while (!isSecondRunnerFinished){
                try {
                    Thread.sleep(500);
                    System.out.println("Publikum jubelt ... ");
                } catch (InterruptedException e) {}
            }
        }).start();

    }
}
