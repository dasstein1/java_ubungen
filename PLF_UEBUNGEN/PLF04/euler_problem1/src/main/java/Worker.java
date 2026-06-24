import java.util.ArrayList;
import java.util.List;

public class Worker implements Runnable {

    private int start;
    private int end;
    private List<Integer> list;

    public Worker(int start, int end) {
        this.start = start;
        this.end = end;
        list = new ArrayList<>();
    }

    public List<Integer> getList() {
        return list;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            if (!list.contains(i)) {
                if (i % 3 == 0 || i % 5 == 0) {
                    System.out.println(i);
                    list.add(i);
                }
            }
        }
    }
}
