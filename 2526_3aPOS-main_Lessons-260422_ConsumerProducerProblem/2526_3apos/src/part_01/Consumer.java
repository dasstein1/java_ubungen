package part_01;

public class Consumer implements Runnable{
    private Stack stack;

    public Consumer(Stack stack){
        this.stack = stack;
    }

    @Override
    public void run() {
        for(;;){
            synchronized (stack) {

                while (stack.isEmpty()){
                    System.out.println(Thread.currentThread().getName() + " part_01.Stack is empty");
                    try {
                        System.out.println(Thread.currentThread().getName() + " waiting ...");
                        stack.wait();
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }
                }

                int value = stack.pop();
                System.out.println(Thread.currentThread().getName() + " pop: " + stack.toString());
                System.out.println(Thread.currentThread().getName() + " notify");
                stack.notifyAll();
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(this.getClass().getSimpleName() + "interrupted from sleep ...");
            }
        }
    }
}
