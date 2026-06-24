public class Queue {
    private int[][][] values;
    private int head = 0, tail = 0, count = 0;

    public Queue(int capacity){
        values = new int[capacity][capacity][capacity];
    }

    public synchronized void put(int[][] grid) {
        while(count == values.length){
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }

        values[tail] = grid;
        tail = (tail + 1) % values.length;
        count++;
        notifyAll();
    }

    public synchronized int[][] take(){
        while(count == 0){
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
        int[][] grid = values[head];
        head = (head + 1) % values.length;
        count--;
        notifyAll();
        return grid;
    }
}
