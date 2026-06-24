package _02_FirstThread;

import java.sql.SQLOutput;

public class _02_01_Job implements Runnable {
    private String name;

    public _02_01_Job(String name) {
        this.name = name;
    }

    StringBuilder sb = new StringBuilder();

    @Override
    public void run() {
        int counter = 1;

        for(;;){
            System.out.println(name + " ");
            counter++;
            System.out.println(counter);

        }
    }
}
