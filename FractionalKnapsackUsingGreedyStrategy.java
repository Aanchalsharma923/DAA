
import java.util.Arrays;

public class KnapsackComparison {

    // CLASS TO STORE ITEM DETAILS
    static class Item {

        int weight;
        int profit;
        double ratio;

        // Constructor initializes item details.
        Item(int weight, int profit) {

            this.weight = weight;
            this.profit = profit;

            // Calculate profit earned per unit of weight.
            this.ratio = (double) profit / weight;
        }
    }


    // ==========================================
    // METHOD 1: FRACTIONAL KNAPSACK USING GREEDY
    // ==========================================

    static double fractionalKnapsack(Item[] items, int capacity) {

        // Sort items in descending order of profit/weight ratio.
        // Highest ratio item will come first.
        Arrays.sort(items, (a, b) ->
                Double.compare(b.ratio, a.ratio)
        );

        double totalProfit = 0;

        // Track the remaining capacity of the bag.
        int remainingCapacity = capacity;

        // Consider each item in sorted order.
        for (Item item : items) {

            // Stop if the bag is completely full.
            if (remainingCapacity == 0) {
                break;
            }

            // CASE 1: Complete item fits inside the bag.
            if (item.weight <= remainingCapacity) {

                // Take the complete item.
                totalProfit += item.profit;

                // Reduce remaining capacity.
                remainingCapacity -= item.weight;

                System.out.println(
                    "Taken completely: Weight = " + item.weight
                    + ", Profit = " + item.profit
                );
            }

            // CASE 2: Complete item does not fit.
            else {

                // Calculate the fraction of item that fits.
                double fraction =
                        (double) remainingCapacity / item.weight;

                // Add profit according to the fraction taken.
                totalProfit += item.profit * fraction;

                System.out.println(
                    "Taken fraction: " + fraction
                    + ", Weight = " + remainingCapacity
                    + ", Profit = " + (item.profit * fraction)
                );

                // Bag is now full.
                remainingCapacity = 0;
            }
        }

        return totalProfit;
    }


    // ==========================================
    // METHOD 2: 0/1 KNAPSACK USING DP
    // ==========================================

    static int zeroOneKnapsack(int[] weight, int[] profit,
                               int capacity) {

        int n = weight.length;

        // DP table stores maximum profit for each
        // number of items and each possible capacity.
        int[][] dp = new int[n + 1][capacity + 1];

        // Fill the DP table.
        for (int i = 1; i <= n; i++) {

            for (int w = 0; w <= capacity; w++) {

                // Option 1: Do not select current item.
                dp[i][w] = dp[i - 1][w];

                // Option 2: Select current item if it fits.
                if (weight[i - 1] <= w) {

                    int includeProfit =
                            profit[i - 1]
                            + dp[i - 1][w - weight[i - 1]];

                    // Store whichever option gives more profit.
                    dp[i][w] = Math.max(
                            dp[i][w],
                            includeProfit
                    );
                }
            }
        }

        // Return maximum achievable profit.
        return dp[n][capacity];
    }


    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        // Number of items.
        int n = 3;

        // Item weights.
        int[] weight = {10, 20, 30};

        // Item profits.
        int[] profit = {60, 100, 120};

        // Maximum capacity of the knapsack.
        int capacity = 50;


        // Create Item objects for Fractional Knapsack.
        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {

            items[i] = new Item(weight[i], profit[i]);
        }


        // FRACTIONAL KNAPSACK RESULT.

        System.out.println("FRACTIONAL KNAPSACK");
        System.out.println("-------------------");

        double fractionalProfit =
                fractionalKnapsack(items, capacity);

        System.out.println(
                "Maximum Fractional Profit: " + fractionalProfit
        );


        // 0/1 KNAPSACK RESULT.

        System.out.println("\n0/1 KNAPSACK");
        System.out.println("------------");

        int zeroOneProfit =
                zeroOneKnapsack(weight, profit, capacity);

        System.out.println(
                "Maximum 0/1 Profit: " + zeroOneProfit
        );


        // COMPARE BOTH APPROACHES.

        System.out.println("\nCOMPARISON");
        System.out.println("----------");

        System.out.println(
                "Fractional Knapsack Profit: " + fractionalProfit
        );

        System.out.println(
                "0/1 Knapsack Profit: " + zeroOneProfit
        );
    }
}


/*
TIME AND SPACE COMPLEXITY:

1. FRACTIONAL KNAPSACK:

   Time Complexity: O(n log n)

   - Calculating profit/weight ratio takes O(n).
   - Sorting items takes O(n log n).
   - Traversing the sorted items takes O(n).

   Space Complexity: O(n) for storing the items.
   Sorting may also use additional implementation-dependent
   memory.

2. 0/1 KNAPSACK:

   Time Complexity: O(n * W)

   - Two nested loops fill the DP table.
   - n = Number of items.
   - W = Knapsack capacity.

   Space Complexity: O(n * W)

   - A 2D DP table is created.

CONCLUSION:

Fractional Knapsack uses Greedy Strategy because
fractions of items can be selected.

0/1 Knapsack uses Dynamic Programming because
items must be selected completely or rejected.
*/
