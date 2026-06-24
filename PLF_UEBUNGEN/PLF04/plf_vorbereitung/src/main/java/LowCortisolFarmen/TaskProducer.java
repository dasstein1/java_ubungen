package LowCortisolFarmen;

import java.util.Random;

public class TaskProducer implements Runnable {

    private TaskQueue taskQueue;
    private Random random = new Random();
    private int max;

    public TaskProducer(TaskQueue taskQueue) {
        this.taskQueue = taskQueue;
    }

    @Override
    public void run() {
        for (;;) {
            synchronized (taskQueue) {
                while (!taskQueue.isFull()) {
                    taskQueue.put(1);
                }
            }
        }
    }
}
