import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SudokuProducer implements Runnable {

    private Queue queue;
    private String fileName;

    public SudokuProducer(Queue queue) {
        this.queue = queue;
        this.fileName = "sudoku.txt";
    }

    @Override
    public void run() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {

                if (line.startsWith("Grid")) {
                    int[][] grid = new int[9][9];

                    for (int r = 0; r < 9; r++) {
                        String rowValues = br.readLine();
                        for  (int c = 0; c < 9; c++) {
                            grid[r][c] = Integer.parseInt(rowValues);
                        }
                    }

                    queue.put(grid);
                    System.out.println("Producer: " + line + " eingelesen");
                }

            }
        } catch (IOException ioex) {
            System.out.println("Something went wrong");
        }
    }
}
