import java.util.concurrent.Callable;

public class Worker implements Callable<Long> {

    private int start;
    private int size;

    public Worker(int start, int size) {
        this.start = start;
        this.size = size;
    }

    public boolean isPrime(int number) {
        for (int i = 3; i * i < number; i+=2) {
            if(number % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Long call() throws Exception {

        Long returnValue = 0L;

        for (int i = start; i < start + size; i++) {
            if(isPrime(i)) {
                returnValue += i;
            }
        }

        return returnValue;
    }
}
