package part_01;

import java.util.Random;

public class Producer implements Runnable{
    private final Stack stack;
    private final Random random = new Random();
    private final int MAX_VALUE = 100;
    private final int MIN_VALUE = 5;
    private static int debugCounter = 0;

    public Producer(Stack stack){
        this.stack = stack;
    }

    @Override
    public void run() {
        for(;;){
            synchronized (stack) {
                System.out.println(Thread.currentThread().getName() + " Wake up");
                while(stack.isFull()){
                    System.out.println(Thread.currentThread().getName() + " part_01.Stack is full");
                    try {
                        stack.wait();
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }
                }

                //int value = random.nextInt(MIN_VALUE, MAX_VALUE);
                int value= debugCounter++;
                stack.push(value);
                System.out.println(Thread.currentThread().getName() + " push " + stack.toString());
                System.out.println(Thread.currentThread().getName() + " notify");
                stack.notifyAll(); // wakeup a random thread
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(this.getClass().getSimpleName() + "interrupted from sleep ...");
            }
        }
    }
}
