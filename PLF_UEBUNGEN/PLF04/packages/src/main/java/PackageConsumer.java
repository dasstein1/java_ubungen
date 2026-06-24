public class PackageConsumer implements Runnable {

    private int packegesToConsume;
    private int processedPackages;
    private int expressPackages;
    private double totalWeight;
    private PackageBuffer buffer;

    public PackageConsumer(int packegesToConsume, PackageBuffer buffer) {
        this.packegesToConsume = packegesToConsume;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (!buffer.isEmpty()) {
            for (int i = 0; i < packegesToConsume; i++) {
                Package pack = buffer.getPackage();
                processedPackages++;
                totalWeight += pack.getWeight();
                if(pack.isExpress()) {
                    expressPackages++;
                }
            }
        }
    }
}
