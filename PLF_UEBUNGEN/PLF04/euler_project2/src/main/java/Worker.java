import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class Worker  implements Runnable {

    private Long start;
    private Long end;
    private List<Long> list;

    public Worker(Long start, Long end) {
        this.start = start;
        this.end = end;
        list = new ArrayList<>();
    }

    public List<Long> getList() {
        return list;
    }

    @Override
    public void run() {
        for (Long i = start; i <= end; i++) {
            Long fib = i-1 + i-2;
            if (fib % 2 == 0) {
                list.add(fib);
                System.out.println(fib);
            }
        }
    }
}
