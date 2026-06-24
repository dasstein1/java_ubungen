public class Main {
    public static void main(String[] args) {
        Buffer buffer = new Buffer(10);

        Producer producer1 = new Producer(buffer);
        Producer producer2 = new Producer(buffer);
        Consumer consumer1 = new Consumer(buffer);
        Consumer consumer2 = new Consumer(buffer);

        Thread producer1_thread = new Thread(producer1);
        Thread producer2_thread = new Thread(producer2);
        Thread consumer1_thread = new Thread(consumer1);
        Thread consumer2_thread = new Thread(consumer2);

        producer1_thread.start();
        producer2_thread.start();
        consumer1_thread.start();
        consumer2_thread.start();
    }
}
