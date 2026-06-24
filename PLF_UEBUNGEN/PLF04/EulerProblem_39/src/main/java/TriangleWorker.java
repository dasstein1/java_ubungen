import java.util.Set;
import java.util.concurrent.Callable;

public class TriangleWorker implements Callable<Set<Triangle>> {

    private Long p;

    public TriangleWorker(Long p) {
        this.p = p;
    }

    @Override
    public Set<Triangle> call() throws Exception {
        return null;
    }
}
