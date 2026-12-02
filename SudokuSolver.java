import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 26: Sudoku Solver using Backtracking
 * ============================================================================
 * Problem Statement:
 *   Given a partially filled 9x9 Sudoku grid (where empty cells are marked
 *   with 0), fill the grid using Backtracking so that every row, every column,
 *   and every 3x3 subgrid contains the digits 1 to 9 exactly once.
 *
 * Step-by-Step Algorithm (Backtracking):
 *   1. Scan the 9x9 grid row by row to find the next empty cell (value == 0).
 *   2. If no empty cell is found, the entire grid is filled -> return true.
 *   3. For the found empty cell (row, col), try placing digits 1 through 9:
 *        a. Check if placing `num` at `board[row][col]` is safe:
 *             - `num` does not already exist in the same `row`.
 *             - `num` does not already exist in the same `col`.
 *             - `num` does not already exist in the 3x3 box containing (row, col).
 *        b. If safe, place `board[row][col] = num`.
 *        c. Recursively call `solveSudoku(board)` to solve the remaining cells.
 *        d. If the recursive call returns true, a complete solution is found!
 *        e. Otherwise, undo the placement (`board[row][col] = 0`) — this is the
 *           BACKTRACK step — and try the next digit.
 *   4. If no digit from 1 to 9 works for this empty cell, return false so the
 *      previous call can try a different digit.
 *
 * Sample Input (9x9 grid, 0 represents an empty cell):
 *   5 3 0 0 7 0 0 0 0
 *   6 0 0 1 9 5 0 0 0
 *   0 9 8 0 0 0 0 6 0
 *   8 0 0 0 6 0 0 0 3
 *   4 0 0 8 0 3 0 0 1
 *   7 0 0 0 2 0 0 0 6
 *   0 6 0 0 0 0 2 8 0
 *   0 0 0 4 1 9 0 0 5
 *   0 0 0 0 8 0 0 7 9
 *
 * Sample Output:
 *   Solved Sudoku Grid:
 *   5 3 4 6 7 8 9 1 2
 *   6 7 2 1 9 5 3 4 8
 *   1 9 8 3 4 2 5 6 7
 *   8 5 9 7 6 1 4 2 3
 *   4 2 6 8 5 3 7 9 1
 *   7 1 3 9 2 4 8 5 6
 *   9 6 1 5 3 7 2 8 4
 *   2 8 7 4 1 9 6 3 5
 *   3 4 5 2 8 6 1 7 9
 * ============================================================================
 */

public class SudokuSolver {

    // Constant for standard Sudoku grid size (9x9).
    static final int SIZE = 9;

    /**
     * Checks whether placing `num` at `board[row][col]` obeys all Sudoku rules.
     *
     * @param board The 9x9 Sudoku grid
     * @param row   Row index (0 to 8)
     * @param col   Column index (0 to 8)
     * @param num   Candidate digit (1 to 9)
     * @return true if safe to place, false otherwise
     */
    public static boolean isSafe(int[][] board, int row, int col, int num) {
        // 1. Check the entire row: if `num` already appears, placement is invalid.
        for (int c = 0; c < SIZE; c++) {
            if (board[row][c] == num) {
                return false;
            }
        }

        // 2. Check the entire column: if `num` already appears, placement is invalid.
        for (int r = 0; r < SIZE; r++) {
            if (board[r][col] == num) {
                return false;
            }
        }

        // 3. Check the 3x3 subgrid (box) containing (row, col).
        // (row - row % 3) gives the starting row of the 3x3 box (0, 3, or 6).
        // (col - col % 3) gives the starting column of the 3x3 box (0, 3, or 6).
        int boxStartRow = row - (row % 3);
        int boxStartCol = col - (col % 3);

        for (int r = boxStartRow; r < boxStartRow + 3; r++) {
            for (int c = boxStartCol; c < boxStartCol + 3; c++) {
                if (board[r][c] == num) {
                    return false;
                }
            }
        }

        // If `num` is absent from the row, column, and 3x3 box, it is safe.
        return true;
    }

    /**
     * Solves the Sudoku board in-place using recursive Backtracking.
     *
     * @param board The 9x9 Sudoku grid
     * @return true if a valid solution is found, false otherwise
     */
    public static boolean solveSudoku(int[][] board) {
        // Scan all cells to find the first empty cell (represented by 0).
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {

                // Process only if the current cell is empty.
                if (board[row][col] == 0) {

                    // Try every digit from 1 to 9 in this empty cell.
                    for (int num = 1; num <= 9; num++) {

                        // Check if `num` can be legally placed at (row, col).
                        if (isSafe(board, row, col, num)) {
                            // Tentatively place `num` in the cell.
                            board[row][col] = num;

                            // Recursively try to solve the rest of the board.
                            if (solveSudoku(board)) {
                                // Solution found; propagate true up the recursion stack.
                                return true;
                            }

                            // BACKTRACK: Placing `num` did not lead to a solution,
                            // so reset the cell to 0 and try the next digit.
                            board[row][col] = 0;
                        }
                    }

                    // If no digit from 1 to 9 worked here, trigger backtracking
                    // to the previous empty cell.
                    return false;
                }
            }
        }

        // Base case: no empty cells remain, meaning the Sudoku is completely solved.
        return true;
    }

    /**
     * Prints the 9x9 Sudoku grid in a clean row-by-row format.
     *
     * @param board The 9x9 Sudoku grid
     */
    public static void printBoard(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                System.out.print(board[row][col] + " ");
            }
            // Move to the next line after printing all 9 columns of a row.
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Scanner to read the 9x9 Sudoku grid from standard input.
        Scanner sc = new Scanner(System.in);

        // Create a 9x9 integer matrix to hold the Sudoku puzzle.
        int[][] board = new int[SIZE][SIZE];

        // Prompt user to enter 81 numbers (0 for empty cells).
        System.out.println("Enter the 9x9 Sudoku grid (use 0 for empty cells):");
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                board[row][col] = sc.nextInt();
            }
        }

        // Attempt to solve the Sudoku puzzle and display the result.
        if (solveSudoku(board)) {
            System.out.println("\nSolved Sudoku Grid:");
            printBoard(board);
        } else {
            System.out.println("\nNo solution exists for the given Sudoku grid.");
        }

        // Close Scanner to free resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let m be the number of empty cells in the 9x9 grid (at most 81) and n = 9
 * be the grid dimension.
 *
 * 1. Best-case Time Complexity: O(n^2) = O(1) for fixed 9x9
 *    Explanation: If the grid is already completely filled (m = 0), `solveSudoku`
 *    scans all 9x9 = 81 cells once, finds no 0s, and immediately returns true.
 *    For a general n x n grid, this takes O(n^2) time; for standard 9x9 Sudoku,
 *    it is constant O(1).
 *
 * 2. Average-case Time Complexity: O(9^m) (much faster in practice due to pruning)
 *    Explanation: At each of the m empty cells, the `isSafe` check prunes
 *    invalid digits immediately, so far fewer than 9 branches are explored per
 *    cell on typical puzzles. However, the theoretical bound remains exponential
 *    in m.
 *
 * 3. Worst-case Time Complexity: O(9^m) (up to O(9^81) for a blank 9x9 grid)
 *    Explanation: In the worst case (e.g., an unsolvable puzzle or nearly empty
 *    grid with late conflicts), each of the m empty cells may try up to 9
 *    digits, leading to 9^m recursive states. Each `isSafe` check takes O(n)
 *    = O(1) time for a 9x9 grid.
 *
 * 4. Space Complexity: O(m) = O(n^2) (or O(1) for fixed 9x9)
 *    Explanation: The Sudoku grid is modified in-place (9x9 = 81 ints). The
 *    only extra space is the recursion call stack, which reaches a maximum
 *    depth of m (number of empty cells, at most 81). For a general n x n
 *    board, stack space is O(n^2); for standard 9x9, it is bounded by O(1).
 * ============================================================================
 */
