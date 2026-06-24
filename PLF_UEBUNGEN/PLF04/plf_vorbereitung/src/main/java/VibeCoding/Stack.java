package VibeCoding;

public class Stack {
    private int[] values;
    private int index;

    public Stack(int amount) {
        values = new int[amount];
        index = 0;
    }

    public boolean isFull() {
        return index == values.length;
    }

    public boolean isEmpty() {
        return index == 0;
    }

    public void push(int value) {
        if (!isFull()) {
            index++;
            values[index] = value;
        } else {
            throw new IllegalStateException("Stack is full");
        }
    }

    public int pop() {
        if (!isEmpty()) {
            return values[index--];
        } else {
            throw new IllegalStateException("Stack is empty");
        }
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < index; i++) {
            sb.append(String.format("%2d", values[i]));
        }
        return !sb.isEmpty() ? "[" + sb.substring(0, sb.length() - 1) + "]" : "[]";

    }
}
