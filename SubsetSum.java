import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 25: Subset Sum Problem using Dynamic Programming
 * ============================================================================
 * Problem Statement:
 *   Given a set of non-negative integers and a target sum, solve the Subset Sum
 *   Problem using Dynamic Programming and determine whether a subset with the
 *   given sum exists.
 *
 * Step-by-Step Algorithm (Bottom-Up Dynamic Programming):
 *   1. Let `n` be the number of elements in `arr[]` and `targetSum` be the
 *      required sum.
 *   2. Create a 2D boolean DP table `dp` of size (n + 1) x (targetSum + 1),
 *      where `dp[i][s]` is `true` if a subset of the first `i` elements has
 *      sum equal to `s`, and `false` otherwise.
 *   3. Base cases:
 *        - `dp[i][0] = true` for all `i` from 0 to n (sum 0 is always possible
 *          using the empty subset).
 *        - `dp[0][s] = false` for all `s` from 1 to targetSum (with 0 elements,
 *          no positive sum can be formed).
 *   4. Fill the DP table row by row (`i` = 1 to n, `s` = 1 to targetSum):
 *        - Current element value is `val = arr[i - 1]`.
 *        - If `val > s`, we cannot include `val`, so:
 *            `dp[i][s] = dp[i - 1][s]`
 *        - Otherwise (`val <= s`), we can either exclude `val` or include `val`:
 *            `dp[i][s] = dp[i - 1][s] || dp[i - 1][s - val]`
 *   5. The final answer is `dp[n][targetSum]`. If true, we can backtrack from
 *      `dp[n][targetSum]` to print one valid subset.
 *
 * Sample Input:
 *   Enter the number of elements: 6
 *   Enter the elements of the set:
 *   3 34 4 12 5 2
 *   Enter the target sum: 9
 *
 * Sample Output:
 *   Subset with sum 9 EXISTS.
 *   One valid subset: 5 4
 * ============================================================================
 */

public class SubsetSum {

    // Determines whether a subset with `targetSum` exists using Dynamic Programming,
    // and prints one such subset if found. Returns true if found, false otherwise.
    public static boolean isSubsetSum(int[] arr, int n, int targetSum) {
        // dp[i][s] will be true if a subset of the first i elements (arr[0..i-1])
        // has a sum equal to s.
        boolean[][] dp = new boolean[n + 1][targetSum + 1];

        // Base case 1: A target sum of 0 can always be formed by choosing an empty subset.
        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        // Base case 2: With 0 elements, any positive sum (1 to targetSum) is impossible.
        // Java initializes boolean arrays to false by default, so this loop is explicit for clarity.
        for (int s = 1; s <= targetSum; s++) {
            dp[0][s] = false;
        }

        // Fill the DP table in bottom-up manner.
        // Outer loop considers adding one element at a time (from 1st to nth element).
        for (int i = 1; i <= n; i++) {
            // Current element being considered (arr is 0-indexed, so index is i - 1).
            int currentValue = arr[i - 1];

            // Inner loop checks every possible sum from 1 up to targetSum.
            for (int s = 1; s <= targetSum; s++) {
                // If currentValue is greater than the current sum s, we cannot include it.
                // So the result is the same as excluding it (using only first i - 1 elements).
                if (currentValue > s) {
                    dp[i][s] = dp[i - 1][s];
                } else {
                    // Otherwise, we have two choices:
                    // 1. Exclude currentValue -> dp[i - 1][s]
                    // 2. Include currentValue -> dp[i - 1][s - currentValue]
                    // If either choice is true, dp[i][s] becomes true.
                    dp[i][s] = dp[i - 1][s] || dp[i - 1][s - currentValue];
                }
            }
        }

        // If dp[n][targetSum] is false, no subset exists.
        if (!dp[n][targetSum]) {
            return false;
        }

        // Backtrack through the DP table to print one valid subset that forms targetSum.
        System.out.println("Subset with sum " + targetSum + " EXISTS.");
        System.out.print("One valid subset: ");
        int i = n;
        int s = targetSum;

        // Walk backwards from (n, targetSum) until the remaining sum becomes 0.
        while (i > 0 && s > 0) {
            // If dp[i - 1][s] is true, then sum `s` was achievable WITHOUT arr[i - 1].
            // Otherwise, arr[i - 1] MUST have been included.
            if (!dp[i - 1][s]) {
                System.out.print(arr[i - 1] + " ");
                // Subtract the included element from the remaining sum.
                s = s - arr[i - 1];
            }
            // Move to the previous element.
            i--;
        }
        System.out.println();

        return true;
    }

    public static void main(String[] args) {
        // Scanner to read input from the user.
        Scanner sc = new Scanner(System.in);

        // Read the number of elements in the set.
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        // Validate number of elements.
        if (n < 0) {
            System.out.println("Number of elements cannot be negative.");
            sc.close();
            return;
        }

        // Array to store the input set.
        int[] arr = new int[n];
        System.out.println("Enter the elements of the set:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Read the target sum.
        System.out.print("Enter the target sum: ");
        int targetSum = sc.nextInt();

        // Validate target sum.
        if (targetSum < 0) {
            System.out.println("Target sum must be non-negative.");
            sc.close();
            return;
        }

        // Solve the Subset Sum problem and print result if no subset exists.
        boolean found = isSubsetSum(arr, n, targetSum);
        if (!found) {
            System.out.println("Subset with sum " + targetSum + " DOES NOT EXIST.");
        }

        // Close Scanner to free resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let n be the number of elements in the set and S be the targetSum.
 *
 * 1. Best-case Time Complexity: O(n * S)
 *    Explanation: In this bottom-up DP approach, the entire (n + 1) x (S + 1)
 *    table is filled regardless of whether a subset is found early. The outer
 *    loop runs n times and the inner loop runs S times, taking O(n * S) time.
 *
 * 2. Average-case Time Complexity: O(n * S)
 *    Explanation: Filling the DP table always requires n * S constant-time
 *    boolean operations, followed by at most n steps during backtracking to
 *    print the subset. Hence, average-case time complexity is O(n * S).
 *
 * 3. Worst-case Time Complexity: O(n * S)
 *    Explanation: Every cell of the DP table is computed once in O(1) time.
 *    Note that this is pseudo-polynomial time because it depends on the
 *    numeric value of targetSum (S), not just the number of elements (n).
 *
 * 4. Space Complexity: O(n * S)
 *    Explanation: We allocate a 2D boolean DP table `dp` of size
 *    (n + 1) x (S + 1), which uses O(n * S) auxiliary space. No recursion stack
 *    is used.
 * ============================================================================
 */
