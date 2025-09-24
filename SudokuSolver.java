/*
 * SudokuSolver.java
 * A straightforward, efficient backtracking Sudoku solver in Java.
 *
 * How to use:
 * 1. Change the `puzzle` array in main() to your 9x9 Sudoku (use 0 for empty cells).
 * 2. Compile:  javac SudokuSolver.java
 * 3. Run:      java SudokuSolver
 *
 * This implementation uses boolean arrays to track used numbers for rows, columns,
 * and 3x3 boxes for O(1) checks and a classic recursive backtrack.
 */

public class SudokuSolver {
    private static final int N = 9;
    private int[][] board;
    private boolean[][] rowUsed;    // rowUsed[r][num] == true if number num is used in row r
    private boolean[][] colUsed;    // colUsed[c][num] == true if number num is used in col c
    private boolean[][] boxUsed;    // boxUsed[boxIndex][num] == true if used in 3x3 box

    public SudokuSolver(int[][] board) {
        this.board = new int[N][N];
        rowUsed = new boolean[N][N + 1];
        colUsed = new boolean[N][N + 1];
        boxUsed = new boolean[N][N + 1];

        // copy board and initialize used arrays
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                int val = board[r][c];
                this.board[r][c] = val;
                if (val != 0) {
                    int box = boxIndex(r, c);
                    rowUsed[r][val] = true;
                    colUsed[c][val] = true;
                    boxUsed[box][val] = true;
                }
            }
        }
    }

    private static int boxIndex(int r, int c) {
        return (r / 3) * 3 + (c / 3);
    }

    // Find next empty cell. Returns int[2] {row, col} or null if none.
    private int[] findEmpty() {
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (board[r][c] == 0) return new int[]{r, c};
            }
        }
        return null;
    }

    // Core solver: recursive backtracking
    public boolean solve() {
        int[] empt = findEmpty();
        if (empt == null) return true; // solved

        int r = empt[0], c = empt[1];
        int box = boxIndex(r, c);

        for (int num = 1; num <= 9; num++) {
            if (!rowUsed[r][num] && !colUsed[c][num] && !boxUsed[box][num]) {
                // place
                board[r][c] = num;
                rowUsed[r][num] = colUsed[c][num] = boxUsed[box][num] = true;

                // recurse
                if (solve()) return true;

                // backtrack
                board[r][c] = 0;
                rowUsed[r][num] = colUsed[c][num] = boxUsed[box][num] = false;
            }
        }

        return false; // trigger backtracking
    }

    public void printBoard() {
        for (int r = 0; r < N; r++) {
            if (r % 3 == 0 && r != 0) System.out.println("------+-------+------");
            for (int c = 0; c < N; c++) {
                if (c % 3 == 0 && c != 0) System.out.print("| ");
                System.out.print(board[r][c] == 0 ? ". " : board[r][c] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Example puzzle: 0 means empty.
        int[][] puzzle = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        SudokuSolver solver = new SudokuSolver(puzzle);

        System.out.println("Input puzzle:");
        solver.printBoard();

        if (solver.solve()) {
            System.out.println("\nSolved puzzle:");
            solver.printBoard();
        } else {
            System.out.println("No solution exists for the given puzzle.");
        }
    }
}
