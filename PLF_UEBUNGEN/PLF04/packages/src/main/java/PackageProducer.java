import java.util.Random;

public class PackageProducer implements Runnable {
    private int packagesToProduce;
    private PackageBuffer buffer;
    private PackageMain main = new PackageMain();

    public PackageProducer(int packagesToProduce, PackageBuffer buffer) {
        this.packagesToProduce = packagesToProduce;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        Random random = new Random();


        while (!buffer.isFull()) {
            for (int i = 0; i < packagesToProduce; i++) {
                boolean express = random.nextDouble() < 0.3;
                buffer.addPackage(new Package(main.getNextPackageId(), random.nextDouble(1,20),express ));

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println(Thread.currentThread().getName() + " finished!");
            }
        }
    }
}
