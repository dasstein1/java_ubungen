public class Vector {
    public float x, y;

    public Vector(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void add(Vector v) {
        this.x += v.x;
        this.y += v.y;
    }

    public double magnitude() {
        return  Math.sqrt(x * x + y * y);
    }
}
