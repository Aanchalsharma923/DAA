import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 22: N-Queens Problem using Backtracking (All Possible Solutions)
 * ============================================================================
 * Problem Statement:
 *   Implement the N-Queens Problem using Backtracking and display all possible
 *   solutions for placing N queens on an N x N chessboard such that no two
 *   queens attack each other (no two share the same row, column, or diagonal).
 *
 * Step-by-Step Algorithm (Backtracking):
 *   1. Create an N x N chessboard `board` initialized with '.' (empty cells).
 *   2. Place queens one row at a time, starting from `row = 0`.
 *   3. Base case: If `row == N`, all N queens have been placed safely:
 *        - Increment `solutionCount` and print the current board.
 *        - Return so backtracking continues to find remaining solutions.
 *   4. For the current `row`, try every column `col` from 0 to N - 1:
 *        a. Check if placing a queen at `(row, col)` is safe (`isSafe`):
 *             - No queen in the same column above `(row, col)`.
 *             - No queen on the upper-left diagonal.
 *             - No queen on the upper-right diagonal.
 *             (We do not need to check below `row` because lower rows are empty.)
 *        b. If safe:
 *             - Place the queen: `board[row][col] = 'Q'`.
 *             - Recursively call `solveNQueens(board, row + 1, n)`.
 *             - Remove the queen: `board[row][col] = '.'` (BACKTRACK) to
 *               explore other columns and find all possible solutions.
 *   5. After exploring all possibilities, print the total number of solutions.
 *
 * Sample Input:
 *   Enter the number of queens (N): 4
 *
 * Sample Output:
 *   Solution 1:
 *   . Q . .
 *   . . . Q
 *   Q . . .
 *   . . Q .
 *
 *   Solution 2:
 *   . . Q .
 *   Q . . .
 *   . . . Q
 *   . Q . .
 *
 *   Total solutions found: 2
 * ============================================================================
 */

public class NQueens {

    // Counter to keep track of total valid solutions found.
    static int solutionCount = 0;

    // Checks whether placing a queen at board[row][col] is safe from attack.
    // Since we place queens row by row from top to bottom, we only check:
    // 1. Column directly above
    // 2. Upper-left diagonal
    // 3. Upper-right diagonal
    public static boolean isSafe(char[][] board, int row, int col, int n) {
        // 1. Check the same column in all rows above `row`.
        for (int r = 0; r < row; r++) {
            if (board[r][col] == 'Q') {
                return false;
            }
        }

        // 2. Check the upper-left diagonal (row decreases, col decreases).
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }

        // 3. Check the upper-right diagonal (row decreases, col increases).
        for (int r = row - 1, c = col + 1; r >= 0 && c < n; r--, c++) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }

        // No attacking queen found; position (row, col) is safe.
        return true;
    }

    // Prints one valid N x N chessboard configuration.
    public static void printBoard(char[][] board, int n) {
        solutionCount++;
        System.out.println("Solution " + solutionCount + ":");
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Recursively places queens row by row to find and display ALL solutions.
    public static void solveNQueens(char[][] board, int row, int n) {
        // Base case: all N queens have been safely placed (rows 0 to n - 1).
        if (row == n) {
            printBoard(board, n);
            return;
        }

        // Try placing a queen in each column of the current row.
        for (int col = 0; col < n; col++) {
            // Only proceed if (row, col) is not attacked by any previously placed queen.
            if (isSafe(board, row, col, n)) {
                // Place the queen at (row, col).
                board[row][col] = 'Q';

                // Recurse to place a queen in the next row.
                solveNQueens(board, row + 1, n);

                // BACKTRACK: Remove the queen from (row, col) so we can try
                // the remaining columns and discover all possible solutions.
                board[row][col] = '.';
            }
        }
    }

    public static void main(String[] args) {
        // Scanner to read board size N from the user.
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of queens (N): ");
        int n = sc.nextInt();

        // Validate input: N must be at least 1.
        if (n <= 0) {
            System.out.println("N must be a positive integer.");
            sc.close();
            return;
        }

        // Initialize the N x N chessboard with '.' representing empty squares.
        char[][] board = new char[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                board[r][c] = '.';
            }
        }

        // Reset solution counter and start backtracking from row 0.
        solutionCount = 0;
        solveNQueens(board, 0, n);

        // Display summary of all solutions found.
        if (solutionCount == 0) {
            System.out.println("No solution exists for N = " + n + ".");
        } else {
            System.out.println("Total solutions found: " + solutionCount);
        }

        // Close Scanner to free resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let N be the number of queens (and dimension of the N x N board).
 *
 * 1. Best-case Time Complexity: O(N! * N) (or O(N!) upper bound)
 * Explanation: Because the program must display ALL possible solutions, it
 * cannot stop after finding the first solution—it always explores the full
 * pruned search tree. Even for small N, the search explores all valid
 * permutations/placements. (For N = 2 or 3, pruning stops early, but
 * asymptotically finding all solutions still follows the N! search tree.)
 *
 * 2. Average-case Time Complexity: O(N!)
 * Explanation: In row 0 we have N choices, in row 1 at most (N - 1) non-
 * conflicting columns, in row 2 at most (N - 2), and so on. `isSafe` prunes
 * diagonal and column conflicts early, so the average number of states
 * visited is bounded by O(N!).
 *
 * 3. Worst-case Time Complexity: O(N! * N)
 * Explanation: Exploring all valid placements takes at most N! recursive
 * nodes in the search tree, and each `isSafe` check (and board print)
 * takes O(N) time, giving a worst-case bound of O(N! * N).
 *
 * 4. Space Complexity: O(N^2)
 * Explanation: The N x N chessboard `board` requires O(N^2) space, and the
 * recursion call stack reaches a maximum depth of N (one frame per row),
 * which uses O(N) stack space. Thus total space complexity is O(N^2).
 * ============================================================================
 */
