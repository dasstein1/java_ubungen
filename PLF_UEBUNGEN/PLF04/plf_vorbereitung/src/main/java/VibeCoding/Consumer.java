package VibeCoding;

public class Consumer implements Runnable {
    private final Stack stack;

    public Consumer(Stack stack) {
        this.stack = stack;
    }

    @Override
    public void run() {
        for (;;) {
            synchronized (stack) {
                while (stack.isEmpty()) {
                    try {
                        stack.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                int value = stack.pop();
                System.out.println(Thread.currentThread().getName() + " pop: " + value);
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
