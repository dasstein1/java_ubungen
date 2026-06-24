package VibeCoding;

import java.util.Random;

public class Producer implements Runnable {

    private final Stack stack;
    private Random random = new Random();
    private final int MAX = 100;
    private final int MIN = 5;
    private static int debugCounter = 0;

    public Producer(Stack stack) {
        this.stack = stack;
    }

    @Override
    public void run() {
        for (;;) {
            synchronized (stack) {
                while (stack.isFull()) {
                    try {
                        stack.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                int value = debugCounter++;
                stack.push(value);
                System.out.println(Thread.currentThread().getName() + " push: " + value);
                System.out.println(Thread.currentThread().getName() + " notify");
                stack.notify();
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
