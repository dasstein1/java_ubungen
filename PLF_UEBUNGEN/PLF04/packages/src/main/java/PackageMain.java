public class PackageMain {
    private int nextPackageId = 1;

    public int getNextPackageId() {
        return nextPackageId++;
    }

    public void printStats(String threadName, int processedPackages, int expressPackages, double totalWeight) {
        System.out.println(threadName + " " +  processedPackages + " " + expressPackages + " " + totalWeight);
    }

    public static void main(String[] args) {
        PackageBuffer buffer = new PackageBuffer(5);

        Thread producer1 = new Thread(new PackageProducer(10, buffer), "Producer 1");
        Thread producer2 = new Thread(new PackageProducer(10, buffer), "Producer 2");
        Thread consumer1 = new Thread(new PackageConsumer(10, buffer), "Consumer 1");
        Thread consumer2 = new Thread(new PackageConsumer(10, buffer), "Consumer 2");

        producer1.start();
        producer2.start();
        consumer1.start();
        consumer2.start();

        try {
            producer1.join();
            producer2.join();
            consumer1.join();
            consumer2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("All threads finished");
    }
}
