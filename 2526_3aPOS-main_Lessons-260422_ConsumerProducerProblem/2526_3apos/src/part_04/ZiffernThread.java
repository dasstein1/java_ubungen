package part_04;

import java.util.*;
import java.util.concurrent.Callable;

public class ZiffernThread implements Callable<Integer> {

    private int MIN;
    private int MAX;

    public ZiffernThread(int MIN, int MAX) {
        this.MIN = MIN;
        this.MAX = MAX;
    }

    @Override
    public Integer call() throws Exception {
        for (int i = MIN; i < MAX; i++) {
            if (sameDigits(i, i*2) && sameDigits(i, i*3) &&  sameDigits(i, i*4) && sameDigits(i, i*5) && sameDigits(i, i*6)) {
                return i;
            }
        }
        return null;
    }

    public static boolean sameDigits(int value, int other) {

        char[] digits = Integer.toString(value).toCharArray();
        char[] otherDigits = Integer.toString(other).toCharArray();

        Arrays.sort(digits);
        Arrays.sort(otherDigits);

        return Arrays.equals(digits, otherDigits);

    }
}
