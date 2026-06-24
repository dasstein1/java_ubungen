public class Consumer implements Runnable{
    private Stack stack;

    public Consumer(Stack stack){
        this.stack = stack;
    }

    @Override
    public void run() {
        for(;;){
            synchronized (stack) {

                if(stack.isEmpty()){
                    System.out.println(Thread.currentThread().getName() + " Stack is empty");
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
                stack.notify();
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(this.getClass().getSimpleName() + "interrupted from sleep ...");
            }
        }
    }
}
