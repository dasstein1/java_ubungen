public class Worker implements Runnable {

    private final int start;
    private final int end;
    public int sumOfNumbers = 0;
    private int pow = 0;

    public Worker(int start, int end, int pow) {
        this.start = start;
        this.end = end;
        this.pow = pow;
    }

    @Override
    public void run() {
        for (int i = start; i < end; i++) {

            if (i < 2) {
                continue;
            }

            if (isFifthPowerSum(i)) {
                sumOfNumbers+=i;
                System.out.println(i);
            }
        }
    }

    public boolean isFifthPowerSum(int number) {
        int temp = number;
        int sum = 0;

        while(temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, pow);
            temp /= 10;
        }

        return sum == number;
    }

    public int getSumOfNumbers() {
        return sumOfNumbers;
    }
}
