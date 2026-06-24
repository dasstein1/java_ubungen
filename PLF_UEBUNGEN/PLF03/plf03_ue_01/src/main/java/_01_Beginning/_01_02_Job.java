package _01_Beginning;

public class _01_02_Job implements Runnable {

    private String name;

    public _01_02_Job(String name) {
        this.name = name;
    }

    @Override
    public void run() {

        int count = 0;

        for (;;) {
            System.out.println(name + " ");
            count++;
            System.out.println(count);
        }
    }
}
