package part_01;

public class ConsumerProducerApplication {
    public static void main(String[] args) {
        Stack stack = new Stack(5);

        // part_01.Consumer & part_01.Producer which will have the stack as instance variable
        int amount = 2;
        Producer[] producers = new Producer[amount];
        Consumer[] consumers = new Consumer[amount];

        for(int i = 0; i < amount; i++){
            producers[i] = new Producer(stack);
        }

        for(int i = 0; i < amount; i++){
            consumers[i] = new Consumer(stack);
        }

        Consumer consumer = new Consumer(stack);

        int counter = 0;
        for(Consumer c : consumers) {
            Thread cons = new Thread(c);
            cons.setName("part_01.Consumer-" + counter++);
            cons.start();
        }

        counter = 0;
        for(Producer p : producers) {
            Thread prod = new Thread(p);
            prod.setName("part_01.Producer-" + counter++);
            prod.start();
        }

        Thread cons = new Thread(consumer);
        cons.setName("ConsumerNextLevel-" + counter++);
        cons.start();

        System.out.println("Bye, bye, ....");

    }
}
