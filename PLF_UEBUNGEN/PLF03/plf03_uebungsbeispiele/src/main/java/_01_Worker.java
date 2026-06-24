public class _01_Worker implements Runnable {

    private int id;
    public _01_Worker(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Thread #" + id + ": " + i);
        }
    }
}
