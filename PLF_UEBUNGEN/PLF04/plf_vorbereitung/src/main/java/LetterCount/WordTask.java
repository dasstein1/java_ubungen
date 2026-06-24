package LetterCount;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

public class WordTask implements Callable<Map<Character, Integer>> {

    private List<String> words;
    private Map<Character, Integer> countMap;

    public WordTask(List<String> words) {
        this.words = words;
        this.countMap = new HashMap<>();
    }

    @Override
    public Map<Character, Integer> call() throws Exception {

        for (String word : words) {
            for (char c : word.toLowerCase().toCharArray()) {
                if (Character.isLetter(c)) {
                    countMap.merge(c, 1, Integer::sum);
                }
            }
        }

        return countMap;
    }
}
