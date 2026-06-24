package ConsumerProducer;

public class Package {

    private int id;
    private double weight;
    private boolean express;

    public Package(int id, double weight, boolean express) {
        this.id = id;
        this.weight = weight;
        this.express = express;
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
