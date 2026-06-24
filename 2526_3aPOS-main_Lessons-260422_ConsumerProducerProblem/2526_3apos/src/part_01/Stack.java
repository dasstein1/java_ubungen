package part_01;

public class Stack {
    private int[] values;
    public int index;

    public Stack(int amount){
        values = new int[amount];
        index = -1;
    }

    public boolean isFull(){
        return index == values.length - 1;
    }

    public boolean isEmpty(){
        return index == -1;
    }

    public void push(int value){
        if(!isFull()){
            index++;
            values[index] = value;
        } else {
            throw new RuntimeException("part_01.Stack is full!");
        }

    }

    public int pop(){
        if(!isEmpty()) {
            return values[index--];
        } else {
            throw new RuntimeException("part_01.Stack is empty!");
        }
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i <= index; i++){
            sb.append(String.format("%2d,", values[i]));
        }
        return sb.length() > 0 ? "[" + sb.substring(0, sb.length() - 1) + "]" : "[]";
    }

    public static void main(String[] args) {
        Stack stack = new Stack(5);
        stack.push(12);
        stack.push(13);
        stack.push(15);
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        while (!stack.isEmpty()){
            stack.pop();
        }

    }
}
