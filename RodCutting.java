import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 27: Rod Cutting Problem using Dynamic Programming
 * ============================================================================
 * Problem Statement:
 *   Given a rod of length `n` and an array `price[]` where `price[i - 1]` is
 *   the selling price of a rod piece of length `i` (from 1 to n), find the
 *   maximum revenue obtainable by cutting the rod and selling the pieces.
 *
 * Step-by-Step Algorithm (Bottom-Up Dynamic Programming):
 *   1. Create an integer array `maxRevenue` of size (n + 1).
 *      `maxRevenue[len]` will store the best revenue possible for length `len`.
 *   2. Set `maxRevenue[0] = 0` (a rod of length 0 gives 0 revenue).
 *   3. Create an array `firstCut` of size (n + 1) to store the optimal first
 *      piece length for each length `len` (so we can print the exact cuts).
 *   4. For each length `len` from 1 to n:
 *        a. Set `best = Integer.MIN_VALUE`.
 *        b. Try every possible first cut `cut` from 1 to `len`:
 *             - `current = price[cut - 1] + maxRevenue[len - cut]`
 *             - If `current > best`, update `best = current` and `firstCut[len] = cut`.
 *        c. Save `maxRevenue[len] = best`.
 *   5. Print the chosen cuts using `firstCut[]` and return `maxRevenue[n]`.
 *
 * Sample Input:
 *   Enter the length of the rod: 8
 *   Enter the prices for lengths 1 to 8:
 *   1 5 8 9 10 17 17 20
 *
 * Sample Output:
 *   Optimal Rod Pieces (Lengths): 2 + 6
 *   Maximum Obtainable Revenue: 22
 * ============================================================================
 */

public class RodCutting {

    // Method to find maximum revenue and print the optimal cuts
    public static int findMaxRevenue(int[] price, int rodLength) {
        // maxRevenue[i] stores the maximum revenue for a rod of length i.
        // We use size (rodLength + 1) so indices 0 to rodLength are valid.
        int[] maxRevenue = new int[rodLength + 1];

        // firstCut[i] stores the best first piece length to cut for rod length i.
        int[] firstCut = new int[rodLength + 1];

        // Base case: a rod of length 0 earns 0 revenue.
        maxRevenue[0] = 0;

        // Outer loop: solve the problem for every rod length from 1 up to rodLength.
        // Smaller lengths are solved first so their answers can be reused.
        for (int len = 1; len <= rodLength; len++) {
            // Initialize best revenue for the current length to a very small value.
            int best = Integer.MIN_VALUE;

            // Inner loop: try every possible first cut from 1 to `len`.
            for (int cut = 1; cut <= len; cut++) {
                // price[cut - 1] is the price of the first piece (0-based indexing).
                // maxRevenue[len - cut] is the already-computed best revenue for the rest.
                int currentRevenue = price[cut - 1] + maxRevenue[len - cut];

                // If this cut gives a higher revenue, update `best` and record the cut.
                if (currentRevenue > best) {
                    best = currentRevenue;
                    firstCut[len] = cut;
                }
            }

            // Store the maximum revenue found for rod length `len`.
            maxRevenue[len] = best;
        }

        // Backtrack through `firstCut` to print the actual piece lengths.
        System.out.print("Optimal Rod Pieces (Lengths): ");
        int remaining = rodLength;
        while (remaining > 0) {
            int piece = firstCut[remaining];
            System.out.print(piece);
            remaining = remaining - piece;

            // Print " + " only if more pieces remain.
            if (remaining > 0) {
                System.out.print(" + ");
            }
        }
        System.out.println();

        // Final answer for the full rod length is in maxRevenue[rodLength].
        return maxRevenue[rodLength];
    }

    public static void main(String[] args) {
        // Create Scanner object to read user input from keyboard.
        Scanner sc = new Scanner(System.in);

        // Read the total length of the rod.
        System.out.print("Enter the length of the rod: ");
        int rodLength = sc.nextInt();

        // Check for valid positive rod length.
        if (rodLength <= 0) {
            System.out.println("Rod length must be greater than 0.");
            sc.close();
            return;
        }

        // Create an array to store prices for piece lengths 1 to rodLength.
        int[] price = new int[rodLength];

        // Read the price for each piece length.
        System.out.println("Enter the prices for lengths 1 to " + rodLength + ":");
        for (int i = 0; i < rodLength; i++) {
            price[i] = sc.nextInt();
        }

        // Call the DP method and display the maximum revenue.
        int answer = findMaxRevenue(price, rodLength);
        System.out.println("Maximum Obtainable Revenue: " + answer);

        // Close Scanner to release resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let n be the length of the rod.
 *
 * 1. Best-case Time Complexity: O(n^2)
 *    Explanation: Even if no cuts are needed (selling the whole rod gives the
 *    best price), the two nested loops still run for every length from 1 to n
 *    and every cut from 1 to len. Total iterations = 1 + 2 + ... + n = n(n+1)/2,
 *    which is O(n^2).
 *
 * 2. Average-case Time Complexity: O(n^2)
 *    Explanation: Regardless of the values in the price array, the DP table
 *    filling always performs n(n+1)/2 iterations, plus at most n steps to
 *    print the cuts. Thus, average-case time is O(n^2).
 *
 * 3. Worst-case Time Complexity: O(n^2)
 *    Explanation: The number of operations depends only on the rod length n.
 *    The outer loop runs n times and the inner loop runs up to n times,
 *    resulting in O(n^2) time in the worst case.
 *
 * 4. Space Complexity: O(n)
 *    Explanation: We use two 1D arrays of size (n + 1) (`maxRevenue` and
 *    `firstCut`) along with the `price` array of size n. There is no 2D table
 *    and no recursion stack, so the space complexity is O(n).
 * ============================================================================
 */
