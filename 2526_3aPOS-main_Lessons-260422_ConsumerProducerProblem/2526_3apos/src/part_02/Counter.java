package part_02;

public class Counter {
    private int value; // = 0 default

    public synchronized void increment(String who){

        try{
            Thread.sleep(10);
        } catch (InterruptedException iex){
            iex.printStackTrace();
        }

        value++;

        System.out.println(who + " called increment");
    }

    public int getValue(){
        return value;
    }
}
