package LowCortisolFarmen;

public class TaskQueue {
    private int[] values;
    private int head;
    private int tail;
    private int count;

    public TaskQueue(int capacity) {
        values = new int[capacity];
    }

    public boolean isFull() {
        return count == values.length;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public synchronized void put(int value) {
        while (count >= values.length) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        values[tail] = value;
        tail = (tail + 1) % values.length;
        count++;
        notifyAll();
        System.out.println(Thread.currentThread().getName() + " put: " + value);
    }

    public synchronized int take() {
        if (count == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        int value = values[head];
        values[head] = 0;
        head = (head + 1) % values.length;
        count--;
        notifyAll();
        System.out.println(Thread.currentThread().getName() + " take: " + value);
        return value;
    }
}
