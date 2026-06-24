package part_02;

public class CounterThread extends Thread{

    private Counter counter;
    private int maxIterations;

    public CounterThread(String name, Counter counter){
        super(name);
        this.counter = counter;
        this.maxIterations = 1000;
    }

    @Override
    public void run() {
        for(int i = 0; i < maxIterations; i++){
            counter.increment(getName()); // getName from Thread
        }
    }
}
