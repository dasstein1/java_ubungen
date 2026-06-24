import java.util.HashMap;
import java.util.List;

public class Worker implements Runnable {
    private int end;
    private int start;
    private List<String> names;
    private int score;
    private HashMap<Character, Integer> map = new HashMap<>();
    private int counter = 1;
    public int sumOfNameScores = 0;

    public Worker(int start, int end,  List<String> names) {
        this.start = start;
        this.end = end;
        this.names = names;

        for (char a = 'A'; a <= 'Z'; a++) {
            map.put(a, counter);
            counter++;
        }
    }

    @Override
    public void run() {
        char[] nameArray;

        for (int i = start; i < end; i++) {
            score = 0;
            nameArray = names.get(i).toCharArray();

            for (int j = 0; j < nameArray.length; j++) {
                score += map.get(nameArray[j]);
            }

            int finalScore = score * (i+1);

            sumOfNameScores += finalScore;

            System.out.println(names.get(i) + ": " + finalScore);
        }
    }
}
