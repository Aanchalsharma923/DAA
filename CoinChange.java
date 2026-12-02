import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 24: Coin Change Problem using Greedy Approach
 * ============================================================================
 * Problem Statement:
 *   Solve the Coin Change Problem to find the minimum number of coins required
 *   to make a given amount using the Greedy approach.
 *
 * Step-by-Step Algorithm (Greedy Approach):
 *   1. Read the number of coin denominations `n`, the denomination values
 *      `coins[0..n-1]`, and the target `amount`.
 *   2. Sort the `coins` array in descending order (largest denomination first),
 *      because the greedy choice is to always pick the largest coin that does
 *      not exceed the remaining amount.
 *   3. Initialize `totalCoins = 0` and `remaining = amount`.
 *   4. Loop through each coin denomination `coins[i]` from largest to smallest:
 *        a. If `coins[i] <= remaining`:
 *             - Calculate `count = remaining / coins[i]` (how many of this coin fit).
 *             - Add `count` to `totalCoins`.
 *             - Reduce `remaining = remaining % coins[i]`.
 *             - Print `coins[i]` `count` times (or record it).
 *        b. If `remaining == 0`, break early because the exact amount is formed.
 *   5. After the loop, if `remaining == 0`, display `totalCoins`.
 *      Otherwise, inform the user that the exact amount cannot be made.
 *
 * Sample Input:
 *   Enter the number of coin denominations: 4
 *   Enter the coin denominations:
 *   1 2 5 10
 *   Enter the target amount: 28
 *
 * Sample Output:
 *   Coins used (Greedy): 10 10 5 2 1
 *   Minimum number of coins required: 5
 * ============================================================================
 */

public class CoinChange {

    // Sorts the coin denominations array in descending order (largest to smallest)
    // using simple Selection Sort so the greedy loop always picks the biggest coin first.
    public static void sortDescending(int[] coins, int n) {
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;

            // Find the largest coin in the unsorted part of the array.
            for (int j = i + 1; j < n; j++) {
                if (coins[j] > coins[maxIndex]) {
                    maxIndex = j;
                }
            }

            // Swap the largest found coin into position i.
            int temp = coins[i];
            coins[i] = coins[maxIndex];
            coins[maxIndex] = temp;
        }
    }

    // Finds and prints the minimum number of coins for `amount` using Greedy choice.
    public static void findMinCoinsGreedy(int[] coins, int n, int amount) {
        // Step 1: Sort coins in descending order so we try largest denominations first.
        sortDescending(coins, n);

        int remaining = amount;
        int totalCoins = 0;

        // StringBuilder-free simple approach: store chosen coins in a basic array or print directly.
        // We print directly as we pick each coin.
        System.out.print("Coins used (Greedy): ");

        // Step 2: Iterate through each denomination from largest to smallest.
        for (int i = 0; i < n; i++) {
            // Skip invalid/non-positive denominations if any.
            if (coins[i] <= 0) {
                continue;
            }

            // If the current coin fits into the remaining amount, take as many as possible.
            if (coins[i] <= remaining) {
                int count = remaining / coins[i];
                totalCoins = totalCoins + count;
                remaining = remaining % coins[i];

                // Print this coin denomination `count` times.
                for (int c = 0; c < count; c++) {
                    System.out.print(coins[i] + " ");
                }
            }

            // Stop early if the exact target amount has already been reached.
            if (remaining == 0) {
                break;
            }
        }
        System.out.println();

        // Step 3: Check whether the exact amount was successfully formed.
        if (remaining == 0) {
            System.out.println("Minimum number of coins required: " + totalCoins);
        } else {
            System.out.println("Exact amount cannot be formed with the given denominations (remaining: " + remaining + ").");
        }
    }

    public static void main(String[] args) {
        // Scanner to read input from standard input.
        Scanner sc = new Scanner(System.in);

        // Read the number of available coin denominations.
        System.out.print("Enter the number of coin denominations: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of denominations must be greater than 0.");
            sc.close();
            return;
        }

        // Read the coin denominations into an array.
        int[] coins = new int[n];
        System.out.println("Enter the coin denominations:");
        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }

        // Read the target amount to form.
        System.out.print("Enter the target amount: ");
        int amount = sc.nextInt();

        if (amount < 0) {
            System.out.println("Target amount cannot be negative.");
            sc.close();
            return;
        }

        if (amount == 0) {
            System.out.println("Coins used (Greedy): None");
            System.out.println("Minimum number of coins required: 0");
            sc.close();
            return;
        }

        // Run the greedy coin change algorithm.
        findMinCoinsGreedy(coins, n, amount);

        // Close Scanner to free system resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let n be the number of coin denominations and k be the total number of
 * coins output (at most `amount` if coin of value 1 is used).
 *
 * 1. Best-case Time Complexity: O(n^2) (or O(n log n) with faster sort)
 *    Explanation: Even if the target amount is formed immediately by the
 *    largest coin (e.g., amount equals the largest coin, so the greedy loop
 *    breaks in 1 step), `sortDescending` using Selection Sort still performs
 *    n(n - 1)/2 comparisons, taking O(n^2) time.
 *    (Note: If the coins are already given sorted and sorting is skipped, the
 *    greedy loop itself takes O(1) best-case time.)
 *
 * 2. Average-case Time Complexity: O(n^2 + k)
 *    Explanation: Sorting takes O(n^2) time, and the greedy selection loop
 *    inspects up to n denominations while printing k chosen coins, taking
 *    O(n + k) time. Thus total average-case time is O(n^2 + k).
 *
 * 3. Worst-case Time Complexity: O(n^2 + k)
 *    Explanation: Selection Sort always takes O(n^2) comparisons, and the
 *    greedy loop checks all n denominations and prints k coins, giving
 *    O(n^2 + k) in the worst case.
 *
 * 4. Space Complexity: O(1) auxiliary space (excluding input array)
 *    Explanation: Sorting is done in-place on `coins[]` and only a few scalar
 *    variables (`remaining`, `totalCoins`, `count`, loop counters) are used.
 *    Including the input array `coins` of size n, total space is O(n).
 * ============================================================================
 */
