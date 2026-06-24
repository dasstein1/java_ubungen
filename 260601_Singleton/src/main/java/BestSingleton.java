import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BestSingleton {

    private static volatile BestSingleton instance;
    private List<String> people;

    private BestSingleton() {
        people = new ArrayList<>();
    }

    public static BestSingleton getInstance() {
        if (instance == null) {
            synchronized (BestSingleton.class) {
                if (instance == null) {
                    instance = new BestSingleton();
                }
            }
        }
        return instance;
    }

    public List<String> readFile(String fileName) throws IOException {
        people.clear(); // verhindert doppelte Einträge

        String path = "src/main/resources/" + fileName;

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(";");

                if (tokens.length >= 4) {
                    people.add(tokens[0]);
                    people.add(tokens[1]);
                    people.add(tokens[2]);
                    people.add(tokens[3]);
                }
            }
        }

        return people;
    }

    public List<String> getPeople() {
        return people;
    }

    public static void main(String[] args) throws IOException {
        BestSingleton singleton = BestSingleton.getInstance();

        List<String> people = singleton.readFile("people.csv");

        System.out.println(people);
    }
}