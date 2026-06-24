public class Launcher {
    private int MAX_VALUE = 0;

    public Launcher() {
        double niner = Math.pow(9, 5);
        MAX_VALUE = (int) (niner*5);
        System.out.println("Maximum number is " + MAX_VALUE);
        runAsThreads(4, 5);
    }

    public void runAsThreads(int threadAmount, int pow) {
        Thread[] threads = new Thread[threadAmount];
        Worker[] workers = new Worker[threadAmount];
        int stepSize = MAX_VALUE / threadAmount;
        for (int i = 0; i < threadAmount; i++) {
            int start = (stepSize * i);
            int end = start + stepSize;
            workers[i] = new Worker(start, end, pow);
            threads[i] = new Thread(workers[i]);
        }

        for (int i = 0; i < threadAmount; i++) {
            threads[i].start();
        }

        for (int i = 0; i < threadAmount; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int sumOfNumbers = 0;

        for (int i = 0; i < threadAmount; i++) {
            sumOfNumbers += workers[i].getSumOfNumbers();
        }

        System.out.println("Sum: " + sumOfNumbers);
    }
}
