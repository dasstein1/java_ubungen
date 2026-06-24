import java.util.concurrent.Callable;

public class SudokuWorker implements Callable<Integer> {

    private int[][] grid;

    public SudokuWorker(int[][] grid) {
        this.grid = grid;
    }

    @Override
    public Integer call() {
        if (solve(0,0)) {
            return grid[0][0]*100 + grid[0][1] * 10 + grid[0][2];
        }
        return 0;
    }

    private boolean solve(int row, int col) {
        if (row == 9) {
            return true;
        }

        if (col == 9) {
            return solve(row + 1, 0);
        }

        if (grid[row][col] != 0) {
            return solve(row, col+1);
        }

        for (int num = 1; num <= 9; num++) {
            if (isValid(row, col, num)) {
                grid[row][col] = num;
                if (solve(row, col+1)) {
                    return true;
                }
                grid[row][col] = 0;
            }
        }
        return false;
    }

    private boolean isValid(int row, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (grid[row][i] == num || grid[i][row] == num) {
                return false;
            }
        }
        int rowStart = row / 3 * 3;
        int colStart = col / 3 * 3;

        for  (int i = rowStart; i < rowStart + 3; i++) {
            for(int j = colStart; j < colStart + 3; j++) {
                if (grid[i][j] == num) {
                    return false;
                }
            }
        }
        return true;
    }
}
