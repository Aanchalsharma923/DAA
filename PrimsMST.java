import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 21: Prim's Algorithm for Minimum Spanning Tree (MST)
 * ============================================================================
 * Problem Statement:
 *   Implement Prim's algorithm to find the Minimum Spanning Tree (MST) and
 *   its total minimum weight for a connected, undirected, weighted graph.
 *
 * Step-by-Step Algorithm (Greedy Approach):
 *   1. Represent the graph using a V x V adjacency matrix `graph`, where
 *      `graph[u][v]` is the weight of the edge between u and v (0 means no edge).
 *   2. Create three arrays of size V:
 *        - `key[i]`: Minimum edge weight connecting vertex i to the current MST.
 *          Initialize all keys to `Integer.MAX_VALUE`, except `key[0] = 0` so
 *          vertex 0 is picked first.
 *        - `parent[i]`: Stores the parent of vertex i in the MST (`parent[0] = -1`).
 *        - `inMST[i]`: Boolean array tracking whether vertex i is already in MST.
 *   3. Repeat V times (to include all V vertices in the MST):
 *        a. Pick the vertex `u` not yet in MST that has the minimum `key[u]`.
 *        b. Mark `inMST[u] = true`.
 *        c. For every adjacent vertex `v` of `u` (where `graph[u][v] > 0`):
 *             - If `v` is not in MST and `graph[u][v] < key[v]`, update:
 *                 `key[v] = graph[u][v]`
 *                 `parent[v] = u`
 *   4. Print the edges `(parent[i], i)` for `i = 1 to V - 1` and sum their
 *      weights to get the Total Minimum Spanning Tree Cost.
 *
 * Sample Input:
 *   Enter the number of vertices (V):
 *   5
 *   Enter the 5x5 weighted adjacency matrix (0 if no edge):
 *   0 2 0 6 0
 *   2 0 3 8 5
 *   0 3 0 0 7
 *   6 8 0 0 9
 *   0 5 7 9 0
 *
 * Sample Output:
 *   Edges in the Minimum Spanning Tree:
 *   0 - 1  (Weight: 2)
 *   1 - 2  (Weight: 3)
 *   0 - 3  (Weight: 6)
 *   1 - 4  (Weight: 5)
 *   Total Minimum Cost of MST: 16
 * ============================================================================
 */

public class PrimsMST {

    // Finds the vertex not yet included in the MST that has the smallest key value.
    // Returns the index of that vertex, or -1 if the graph is disconnected.
    public static int findMinKeyVertex(int[] key, boolean[] inMST, int V) {
        int minKey = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < V; v++) {
            // Consider only vertices not yet in MST whose key is smaller than minKey.
            if (!inMST[v] && key[v] < minKey) {
                minKey = key[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    // Builds and prints the Minimum Spanning Tree using Prim's greedy algorithm.
    public static void primMST(int[][] graph, int V) {
        // parent[v] stores the vertex connected to v in the MST.
        int[] parent = new int[V];

        // key[v] stores the minimum weight edge connecting v to the growing MST.
        int[] key = new int[V];

        // inMST[v] is true if vertex v has already been added to the MST.
        boolean[] inMST = new boolean[V];

        // Initialize all keys to infinity (MAX_VALUE) and inMST flags to false.
        for (int i = 0; i < V; i++) {
            key[i] = Integer.MAX_VALUE;
            inMST[i] = false;
        }

        // Start from vertex 0: its key is 0 so it is selected first, and it has no parent.
        key[0] = 0;
        parent[0] = -1;

        // Loop V - 1 times (actually V iterations to mark all V vertices in MST).
        for (int count = 0; count < V; count++) {
            // Step 1: Pick the minimum-key vertex `u` not yet in MST.
            int u = findMinKeyVertex(key, inMST, V);

            // If u == -1, remaining vertices are unreachable (graph is disconnected).
            if (u == -1) {
                System.out.println("Graph is disconnected. MST cannot span all vertices.");
                return;
            }

            // Step 2: Include vertex `u` in the MST.
            inMST[u] = true;

            // Step 3: Update key values and parents of all adjacent vertices of `u`.
            for (int v = 0; v < V; v++) {
                // Conditions:
                // 1. graph[u][v] > 0  -> an edge exists between u and v
                // 2. !inMST[v]        -> v is not yet in the MST
                // 3. graph[u][v] < key[v] -> this edge is lighter than the best known edge to v
                if (graph[u][v] > 0 && !inMST[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        // Print the resulting MST edges and calculate the total minimum weight.
        int totalCost = 0;
        System.out.println("Edges in the Minimum Spanning Tree:");
        for (int i = 1; i < V; i++) {
            int weight = graph[i][parent[i]];
            System.out.println(parent[i] + " - " + i + "  (Weight: " + weight + ")");
            totalCost = totalCost + weight;
        }
        System.out.println("Total Minimum Cost of MST: " + totalCost);
    }

    public static void main(String[] args) {
        // Scanner to read graph size and adjacency matrix from user.
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of vertices (V): ");
        int V = sc.nextInt();

        if (V <= 0) {
            System.out.println("Number of vertices must be positive.");
            sc.close();
            return;
        }

        // Read the V x V weighted adjacency matrix.
        int[][] graph = new int[V][V];
        System.out.println("Enter the " + V + "x" + V + " weighted adjacency matrix (0 if no edge):");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        // Run Prim's algorithm to find and display the MST.
        primMST(graph, V);

        // Close Scanner to free resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let V be the number of vertices in the graph.
 *
 * 1. Best-case Time Complexity: O(V^2)
 *    Explanation: Using an adjacency matrix, the outer loop runs V times. In
 *    each iteration, `findMinKeyVertex` scans all V vertices (O(V)), and the
 *    inner loop scans all V columns of row `u` (O(V)). Thus, total time is
 *    V * (V + V) = O(V^2) regardless of edge weights.
 *
 * 2. Average-case Time Complexity: O(V^2)
 *    Explanation: Every vertex is visited once and its entire adjacency matrix
 *    row of length V is inspected, along with a linear scan of `key[]` of size
 *    V. Therefore, average-case time is O(V^2).
 *
 * 3. Worst-case Time Complexity: O(V^2)
 *    Explanation: Even in a complete graph (all V*(V-1)/2 edges present), the
 *    algorithm performs exactly V iterations of two O(V) loops, giving O(V^2).
 *    (Note: With an adjacency list and a binary min-heap, Prim's runs in
 *    O((V + E) log V), which is faster for sparse graphs.)
 *
 * 4. Space Complexity: O(V) auxiliary space (excluding input matrix)
 *    Explanation: We use three 1D arrays of size V: `parent[]`, `key[]`, and
 *    `inMST[]`, which take O(V) auxiliary space. Including the V x V input
 *    adjacency matrix `graph`, total space is O(V^2).
 * ============================================================================
 */
