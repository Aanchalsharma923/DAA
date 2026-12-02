//Solve the Travelling Salesman Problem using Dynamic Programming and determine the minimum-cost tour.


public class TSPDynamicProgramming {

    static final int INF = 1000000000;

    public static void main(String[] args) {

        // Number of cities.
        int n = 4;

        // Cost matrix representing distances between cities.
        // cost[i][j] = cost of travelling from city i to city j.
        int[][] cost = {
            {0,  10, 15, 20},
            {10, 0,  35, 25},
            {15, 35, 0,  30},
            {20, 25, 30, 0}
        };

        // Total number of possible city combinations.
        // For 4 cities, 2^4 = 16 masks.
        int totalMasks = 1 << n;

        // DP table:
        // dp[mask][u] stores the minimum cost of starting
        // from city 0, visiting all cities in 'mask',
        // and finishing at city u.
        int[][] dp = new int[totalMasks][n];

        // Parent table stores the previous city.
        // It helps reconstruct the minimum-cost route.
        int[][] parent = new int[totalMasks][n];


        // Initialize DP and parent tables.
        for (int mask = 0; mask < totalMasks; mask++) {

            for (int city = 0; city < n; city++) {

                dp[mask][city] = INF;

                parent[mask][city] = -1;
            }
        }


        // Starting condition:
        // We begin at city 0.
        // Only city 0 is visited.
        // Current travel cost is 0.
        dp[1][0] = 0;


        // PROCESS ALL POSSIBLE VISITED-CITY COMBINATIONS.

        for (int mask = 1; mask < totalMasks; mask++) {

            // Try every city as the current ending city.
            for (int u = 0; u < n; u++) {

                // Skip if city u is not visited.
                if ((mask & (1 << u)) == 0) {
                    continue;
                }

                // Skip unreachable states.
                if (dp[mask][u] == INF) {
                    continue;
                }


                // Try moving from city u to another city v.
                for (int v = 0; v < n; v++) {

                    // Check whether city v is already visited.
                    if ((mask & (1 << v)) != 0) {
                        continue;
                    }

                    // Add city v to the visited-city mask.
                    int newMask = mask | (1 << v);

                    // Calculate the cost of reaching city v.
                    int newCost = dp[mask][u] + cost[u][v];

                    // Update if this route is cheaper.
                    if (newCost < dp[newMask][v]) {

                        dp[newMask][v] = newCost;

                        // Remember the previous city.
                        parent[newMask][v] = u;
                    }
                }
            }
        }


        // FIND THE MINIMUM COST TO RETURN TO CITY 0.

        // Mask where all cities are visited.
        int allVisited = totalMasks - 1;

        int minCost = INF;

        int lastCity = -1;

        // Try returning to city 0 from every possible
        // final city.
        for (int city = 1; city < n; city++) {

            int totalCost = dp[allVisited][city] + cost[city][0];

            // Select the route with minimum total cost.
            if (totalCost < minCost) {

                minCost = totalCost;

                lastCity = city;
            }
        }


        // DISPLAY MINIMUM COST.

        System.out.println("Minimum Tour Cost: " + minCost);


        // RECONSTRUCT THE TOUR USING PARENT TABLE.

        int[] route = new int[n + 1];

        // The tour ends by returning to city 0.
        route[n] = 0;

        // Start reconstruction from the last city.
        int currentCity = lastCity;

        int currentMask = allVisited;

        route[n - 1] = currentCity;

        // Move backwards through the parent table.
        for (int i = n - 1; i >= 1; i--) {

            // Find the previous city.
            int previousCity = parent[currentMask][currentCity];

            // Remove current city from the visited mask.
            currentMask = currentMask ^ (1 << currentCity);

            // Move to the previous city.
            currentCity = previousCity;

            // Store the city in the route.
            route[i - 1] = currentCity;
        }


        // DISPLAY THE COMPLETE TOUR.

        System.out.print("Minimum Cost Tour: ");

        for (int i = 0; i <= n; i++) {

            System.out.print(route[i]);

            if (i < n) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
    }
}

/*
TIME AND SPACE COMPLEXITY:

1. TIME COMPLEXITY: O(n^2 * 2^n)

   - There are 2^n possible visited-city combinations.
   - For every combination, we consider up to n cities.
   - For each city, we try up to n possible next cities.

2. SPACE COMPLEXITY: O(n * 2^n)

   - DP table requires O(n * 2^n) space.
   - Parent table also requires O(n * 2^n) space.
   - Both tables together remain O(n * 2^n).

3. ROUTE RECONSTRUCTION:
   - Takes O(n) time.

CONCLUSION:
Dynamic Programming with Bitmasking finds the
minimum-cost tour by storing results of smaller
subproblems instead of checking every possible route.
*/


//Implement TSP using Dynamic Programming and compare its complexity with brute-force solution for small inputs.


public class TSPComparison {

    static final int INF = 1000000000;


    // ==========================================
    // METHOD 1: TSP USING BRUTE FORCE
    // ==========================================

    static int tspBruteForce(
            int[][] cost,
            boolean[] visited,
            int currentCity,
            int count,
            int currentCost) {

        int n = cost.length;

        // BASE CASE:
        // If all cities have been visited,
        // return to the starting city (city 0).
        if (count == n) {
            return currentCost + cost[currentCity][0];
        }

        // Initially, minimum cost is infinity.
        int minCost = INF;

        // Try visiting every unvisited city.
        for (int nextCity = 0; nextCity < n; nextCity++) {

            // Check whether the city is already visited.
            if (!visited[nextCity]) {

                // Mark the city as visited.
                visited[nextCity] = true;

                // Recursively explore the route
                // by moving to the next city.
                int routeCost = tspBruteForce(
                        cost,
                        visited,
                        nextCity,
                        count + 1,
                        currentCost + cost[currentCity][nextCity]
                );

                // Store the minimum route cost.
                minCost = Math.min(minCost, routeCost);

                // BACKTRACKING:
                // Unmark the city so that it can be
                // considered in other possible routes.
                visited[nextCity] = false;
            }
        }

        // Return the cheapest route found.
        return minCost;
    }


    // ==========================================
    // METHOD 2: TSP USING DYNAMIC PROGRAMMING
    // ==========================================

    static int tspDP(int[][] cost) {

        int n = cost.length;

        // Total possible visited-city combinations.
        // For n cities, total masks = 2^n.
        int totalMasks = 1 << n;

        // DP table:
        // dp[mask][u] stores the minimum cost of
        // starting at city 0, visiting all cities
        // represented by mask, and ending at city u.
        int[][] dp = new int[totalMasks][n];

        // Initialize all DP values to infinity.
        for (int mask = 0; mask < totalMasks; mask++) {

            for (int city = 0; city < n; city++) {

                dp[mask][city] = INF;
            }
        }

        // Starting point:
        // City 0 is visited and the cost is zero.
        dp[1][0] = 0;


        // Process every possible visited-city combination.
        for (int mask = 1; mask < totalMasks; mask++) {

            // Try every city as the current city.
            for (int u = 0; u < n; u++) {

                // Skip if city u is not in the current mask.
                if ((mask & (1 << u)) == 0) {
                    continue;
                }

                // Skip unreachable states.
                if (dp[mask][u] == INF) {
                    continue;
                }

                // Try moving to every unvisited city.
                for (int v = 0; v < n; v++) {

                    // Skip if city v is already visited.
                    if ((mask & (1 << v)) != 0) {
                        continue;
                    }

                    // Add city v to the visited mask.
                    int newMask = mask | (1 << v);

                    // Calculate the new travel cost.
                    int newCost = dp[mask][u] + cost[u][v];

                    // Update if the new route is cheaper.
                    dp[newMask][v] = Math.min(
                            dp[newMask][v],
                            newCost
                    );
                }
            }
        }


        // All cities have been visited.
        int allVisited = totalMasks - 1;

        // Find the minimum cost of returning to city 0.
        int minCost = INF;

        for (int city = 1; city < n; city++) {

            int totalCost = dp[allVisited][city] + cost[city][0];

            minCost = Math.min(minCost, totalCost);
        }

        return minCost;
    }


    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        // Number of cities.
        int n = 4;

        // Cost matrix representing travel costs.
        int[][] cost = {
            {0,  10, 15, 20},
            {10, 0,  35, 25},
            {15, 35, 0,  30},
            {20, 25, 30, 0}
        };


        // BRUTE FORCE EXECUTION.

        // Initially, no city is visited.
        boolean[] visited = new boolean[n];

        // Mark starting city 0 as visited.
        visited[0] = true;

        long startBrute = System.nanoTime();

        int bruteResult = tspBruteForce(
                cost,
                visited,
                0,
                1,
                0
        );

        long endBrute = System.nanoTime();

        long bruteTime = endBrute - startBrute;


        // DYNAMIC PROGRAMMING EXECUTION.

        long startDP = System.nanoTime();

        int dpResult = tspDP(cost);

        long endDP = System.nanoTime();

        long dpTime = endDP - startDP;


        // DISPLAY RESULTS.

        System.out.println("TSP COMPARISON");
        System.out.println("-------------------------");

        System.out.println("Brute Force Minimum Cost: " + bruteResult);

        System.out.println("Dynamic Programming Minimum Cost: " + dpResult);

        System.out.println("\nExecution Time Comparison:");

        System.out.println("Brute Force Time: " + bruteTime + " ns");

        System.out.println("DP Time: " + dpTime + " ns");

        // Verify whether both approaches give the same result.
        if (bruteResult == dpResult) {

            System.out.println("\nBoth approaches give the same minimum cost.");

        } else {

            System.out.println("\nResults do not match.");
        }
    }
}


/*
TIME AND SPACE COMPLEXITY:

1. BRUTE FORCE:

   Time Complexity: O(n!)

   - It explores every possible ordering of cities.
   - There are (n-1)! possible tours when city 0
     is fixed as the starting city.
   - O(n!) is a valid upper bound.

   Space Complexity: O(n)

   - Visited array requires O(n) space.
   - Recursive call stack requires O(n) space.


2. DYNAMIC PROGRAMMING:

   Time Complexity: O(n^2 * 2^n)

   - There are 2^n possible visited-city combinations.
   - Each combination considers up to n current cities.
   - Each current city considers up to n next cities.

   Space Complexity: O(n * 2^n)

   - DP table stores 2^n rows and n columns.


CONCLUSION:

Brute Force checks every possible route.
Dynamic Programming stores previously calculated
results and avoids repeated computations.

DP is generally more efficient for larger inputs,
although both approaches become expensive as n grows.
*/
