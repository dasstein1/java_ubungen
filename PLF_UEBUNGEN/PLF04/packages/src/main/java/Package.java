public class Package {
    private int id;
    private double weight;
    private boolean express;

    public Package(int id, double weight, boolean express) {
        this.id = id;
        this.weight = weight;
        this.express = express;
    }

    public boolean isExpress() {
        return express;
    }

    public double getWeight() {
        return weight;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Package{" +
                "id=" + id +
                ", weight=" + weight +
                ", express=" + express +
                '}';
    }
}
