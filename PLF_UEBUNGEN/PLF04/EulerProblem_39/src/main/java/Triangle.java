import java.util.Objects;

public class Triangle {
    public Long sideA;
    public Long sideB;
    public Long sideC;
    public Long p;

    public boolean isSame(Triangle triangle, Triangle other) {
        if (Objects.equals(triangle.p, other.p)) {
            return true;
        }
        return false;
    }
}
