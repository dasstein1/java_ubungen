package _05_uebung01;

import java.util.ArrayList;
import java.util.List;

public class namesThread implements Runnable {

    private final String name;
    private final List<String> names =  new ArrayList<>();

    public namesThread(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        if (!names.contains(name)) {
            if (name.length() >= 5) {
                names.add(name);
            }
        }
    }

    public List<String> getNames() {
        return names;
    }
}
