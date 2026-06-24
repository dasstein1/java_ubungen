import java.util.List;

public class _02_Worker implements Runnable {

    private int start;
    private int end;
    public int sum;
    public List<Integer> list;

    public _02_Worker(int start, int end, List<Integer> list) {
        this.start = start;
        this.end = end;
        this.list = list;
    }

    @Override
    public void run() {
        for  (int i = start; i < end; i++) {
            sum += list.get(i);
        }
        System.out.println("sum = " + sum);
    }
}
