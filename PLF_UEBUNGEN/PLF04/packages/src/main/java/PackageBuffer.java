import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PackageBuffer {
    private List<Package> packages = new ArrayList<>();
    private int maxCapacity;

    public PackageBuffer(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public synchronized void addPackage(Package p) {
        while (packages.size() == maxCapacity) {
            System.out.println("Buffer full - " + Thread.currentThread().getName() + " has to wait!");
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
        packages.add(p);
        System.out.println(Thread.currentThread().getName() + " added package " + p);
        notifyAll();
    }

    public synchronized Package getPackage() {
        while (packages.size() == 0) {
            System.out.println("Buffer empty - " + Thread.currentThread().getName() + " has to wait!");
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }

        int packageId = 0;

        Optional<Package> expressPackage = packages.stream()
                .filter(e -> e.isExpress())
                .findAny();

        if (expressPackage.isPresent()) {
            packageId = packages.indexOf(expressPackage.get());
        }

        Package p = packages.get(packageId);
        packages.remove(p);
        notifyAll();
        System.out.println(p.getId() + " has been removed");
        return p;
    }

    public boolean isEmpty() {
        return packages.isEmpty();
    }

    public boolean isFull() {
        return packages.size() == maxCapacity;
    }
}
