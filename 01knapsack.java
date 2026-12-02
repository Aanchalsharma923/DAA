//Solve the 0/1 Knapsack Problem using Dynamic Programming and display the selected items.
public class KnapsackDP {

    public static void main(String[] args) {

        // Number of available items.
        int n = 4;

        // Weight of each item.
        int[] weight = {1, 3, 4, 5};

        // Profit/value of each item.
        int[] profit = {1, 4, 5, 7};

        // Maximum capacity of the knapsack.
        int capacity = 7;


        // DP TABLE:
        // dp[i][w] represents the maximum profit
        // using the first i items with capacity w.

        int[][] dp = new int[n + 1][capacity + 1];


        // FILL THE DP TABLE.

        // i represents the number of items considered.
        for (int i = 1; i <= n; i++) {

            // w represents the current bag capacity.
            for (int w = 0; w <= capacity; w++) {

                // OPTION 1: Do not select the current item.
                // In this case, profit remains the same
                // as the previous row.
                dp[i][w] = dp[i - 1][w];


                // OPTION 2: Select the current item,
                // but only if its weight fits in the bag.
                if (weight[i - 1] <= w) {

                    // Calculate profit if we select the item.
                    int includeProfit = profit[i - 1]
                                      + dp[i - 1][w - weight[i - 1]];

                    // Compare selecting and not selecting.
                    // Store whichever gives maximum profit.
                    dp[i][w] = Math.max(
                        dp[i][w],
                        includeProfit
                    );
                }
            }
        }


        // DISPLAY MAXIMUM PROFIT.

        System.out.println("Maximum Profit: " + dp[n][capacity]);


        // FIND THE SELECTED ITEMS.

        System.out.println("\nSelected Items:");

        int w = capacity;

        // Start from the last cell of the DP table.
        // Move backwards to identify selected items.
        for (int i = n; i > 0; i--) {

            // If the value differs from the previous row,
            // the current item was selected.
            if (dp[i][w] != dp[i - 1][w]) {

                System.out.println(
                    "Item " + i
                    + " | Weight: " + weight[i - 1]
                    + " | Profit: " + profit[i - 1]
                );

                // Reduce remaining capacity because
                // this item has been selected.
                w = w - weight[i - 1];
            }
        }
    }
}

/*
TIME AND SPACE COMPLEXITY:

1. TIME COMPLEXITY: O(n * W)
   - n = Number of items.
   - W = Knapsack capacity.
   - Two nested loops fill the DP table.
   - Each cell requires constant-time operations.

2. SPACE COMPLEXITY: O(n * W)
   - A 2D DP table of size (n+1) * (W+1)
     is created.

3. ITEM SELECTION:
   - Backtracking through the DP table takes O(n) time.
   - It identifies which items were selected.

CONCLUSION:
Dynamic Programming finds the maximum possible profit
without exceeding the knapsack capacity.
It also allows us to identify the selected items.
*/



//Solve 0/1 Knapsack for multiple test cases and compare the results with different capacities.

public class KnapsackMultipleCases {

    // METHOD: SOLVE 0/1 KNAPSACK USING DP

    static int knapsack(int[] weight, int[] profit, int capacity) {

        // Number of available items.
        int n = weight.length;

        // Create DP table.
        // dp[i][w] stores the maximum profit using
        // the first i items with capacity w.
        int[][] dp = new int[n + 1][capacity + 1];


        // Fill the DP table row by row.
        for (int i = 1; i <= n; i++) {

            // Try every possible capacity.
            for (int w = 0; w <= capacity; w++) {

                // OPTION 1: Do not select the current item.
                dp[i][w] = dp[i - 1][w];


                // OPTION 2: Select the current item
                // if its weight does not exceed capacity.
                if (weight[i - 1] <= w) {

                    // Calculate profit if the item is selected.
                    int includeProfit = profit[i - 1]
                            + dp[i - 1][w - weight[i - 1]];

                    // Choose the option with maximum profit.
                    dp[i][w] = Math.max(
                            dp[i][w],
                            includeProfit
                    );
                }
            }
        }

        // Return maximum profit for this capacity.
        return dp[n][capacity];
    }


    // MAIN METHOD

    public static void main(String[] args) {

        // Weight of each item.
        int[] weight = {1, 3, 4, 5};

        // Profit of each item.
        int[] profit = {1, 4, 5, 7};

        // Different capacities for different test cases.
        int[] capacities = {5, 7, 10};

        // Number of test cases.
        int testCases = capacities.length;


        System.out.println("0/1 KNAPSACK - MULTIPLE TEST CASES");
        System.out.println("----------------------------------");

        // Execute Knapsack separately for each capacity.
        for (int i = 0; i < testCases; i++) {

            // Get the capacity for the current test case.
            int capacity = capacities[i];

            // Calculate maximum possible profit.
            int maxProfit = knapsack(weight, profit, capacity);

            // Display the result.
            System.out.println("\nTest Case " + (i + 1));

            System.out.println("Capacity: " + capacity);

            System.out.println("Maximum Profit: " + maxProfit);
        }
    }
}

/*
TIME AND SPACE COMPLEXITY:

1. TIME COMPLEXITY PER TEST CASE: O(n * W)
   - n = Number of items.
   - W = Current knapsack capacity.
   - Two nested loops fill the DP table.

2. SPACE COMPLEXITY PER TEST CASE: O(n * W)
   - A 2D DP table is created.

3. TOTAL TIME COMPLEXITY:
   O(T * n * Wmax)
   - T = Number of test cases.
   - Wmax = Largest capacity among test cases.
   - This is an upper bound when each case is solved
     independently.

4. TOTAL SPACE COMPLEXITY:
   O(n * Wmax)
   - Only one DP table is created at a time.
   - The table is recreated for each test case.

CONCLUSION:
Dynamic Programming solves each test case independently.
Increasing the knapsack capacity can allow more items
to be selected and may increase the maximum profit.
*/
