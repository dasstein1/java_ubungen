package VibeCoding;

public class App {
    public static void main(String[] args) {
        Stack stack = new Stack(10);
        int amountProducer = 2;
        int amountConsumer = 2;
        Producer[] producers = new Producer[amountProducer];
        Consumer[] consumers = new Consumer[amountConsumer];

        for  (int i = 0; i < amountProducer; i++) {
            producers[i] = new Producer(stack);
        }
        for  (int i = 0; i < amountConsumer; i++) {
            consumers[i] = new Consumer(stack);
        }

        int counter = 0;

        for (Consumer consumer : consumers) {
            Thread thread = new Thread(consumer);
            thread.start();
        }

        for  (Producer producer : producers) {
            Thread thread = new Thread(producer);
            thread.start();
        }
    }
}
