package part_02;

public class SyncPartTwo {
    public static void main(String[] args) {
        Counter counter = new Counter();

        // this is not software developing! this is kindergarten
        CounterThread ct1 = new CounterThread("counter1", counter);
        CounterThread ct2 = new CounterThread("counter2", counter);

        ct1.start();
        ct2.start();

        try{
            ct1.join();
            ct2.join();
        } catch (InterruptedException iex){
            iex.printStackTrace();
        }

        System.out.println("the value is: " + counter.getValue());
    }
}
