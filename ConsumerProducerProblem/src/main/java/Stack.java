import java.util.Arrays;

public class Stack {

    public int[] values;
    public int index;

    public Stack(int capacity) {
        this.values = new int[capacity];
        index = -1;
    }

    public boolean isEmpty() {
        return index == -1;
    }

    public boolean isFull() {
        return index == values.length - 1;
    }

    public void push(int value) {
        if (!isFull()) {
            index++;
            values[index] = value;
        }
    }

    public int pop() {
        if (!isEmpty()) {
            return values[index--];
        } else {
            throw new RuntimeException("Stack is empty");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= index; i++) {
            sb.append(String.format("%2d %2d\n", i, values[i]));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Stack stack = new Stack(5);
        stack.push(12);
        stack.push(13);
        stack.push(15);
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
    }
}
