import java.util.Random;

public class Producer implements Runnable{
    private Stack stack;
    private int MIN_VALUE = 5;
    private int MAX_VALUE = 100;

    private final Random random = new Random();

    public Producer(Stack stack) {
        this.stack = stack;
    }

    @Override
    public void run() {
        for(;;) {
            stack.push(random.nextInt(MIN_VALUE, MAX_VALUE));

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(this.getClass().getSimpleName() + " was interrupted");
            }
        }
    }
}
