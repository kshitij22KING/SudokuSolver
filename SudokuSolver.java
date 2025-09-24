public class SudokuSolver {
    private static final int N = 9;
    private int[][] board;
    private boolean[][] rowUsed;   
    private boolean[][] colUsed;    
    private boolean[][] boxUsed;   

    public SudokuSolver(int[][] board) {
        this.board = new int[N][N];
        rowUsed = new boolean[N][N + 1];
        colUsed = new boolean[N][N + 1];
        boxUsed = new boolean[N][N + 1];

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

    private int[] findEmpty() {
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (board[r][c] == 0) return new int[]{r, c};
            }
        }
        return null;
    }

    public boolean solve() {
        int[] empt = findEmpty();
        if (empt == null) return true; 

        int r = empt[0], c = empt[1];
        int box = boxIndex(r, c);

        for (int num = 1; num <= 9; num++) {
            if (!rowUsed[r][num] && !colUsed[c][num] && !boxUsed[box][num]) {
                
                board[r][c] = num;
                rowUsed[r][num] = colUsed[c][num] = boxUsed[box][num] = true;

                if (solve()) return true;

                board[r][c] = 0;
                rowUsed[r][num] = colUsed[c][num] = boxUsed[box][num] = false;
            }
        }

        return false; 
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
