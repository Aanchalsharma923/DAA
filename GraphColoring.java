import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 23: Graph Coloring Problem for 4 Nodes using Backtracking
 * ============================================================================
 * Problem Statement:
 *   Given an undirected graph with 4 nodes (represented as a 4x4 adjacency
 *   matrix) and `m` available colors, assign a color (from 1 to m) to each
 *   node using Backtracking such that no two adjacent nodes have the same color.
 *
 * Step-by-Step Algorithm (Backtracking):
 *   1. Represent the 4-node graph using a 4x4 adjacency matrix `graph[4][4]`,
 *      where `graph[u][v] == 1` means an edge exists between node u and node v.
 *   2. Create an integer array `colors[4]` initialized to 0 (0 means uncolored).
 *   3. Start with `node = 0` and try assigning colors `c` from 1 to `m`:
 *        a. Check if assigning color `c` to `node` is safe (`isSafe`):
 *             - Loop through all nodes `i` from 0 to 3.
 *             - If `graph[node][i] == 1` (adjacent) and `colors[i] == c`,
 *               return false.
 *        b. If safe, set `colors[node] = c`.
 *        c. Recursively call `solveGraphColoring(graph, m, colors, node + 1)`.
 *        d. If the recursive call returns true, a valid coloring is found!
 *        e. Otherwise, reset `colors[node] = 0` (BACKTRACK) and try the next color.
 *   4. Base case: when `node == 4`, all 4 nodes are colored safely -> return true.
 *   5. If no color from 1 to `m` works for `node`, return false.
 *
 * Sample Input (4x4 adjacency matrix and 3 colors):
 *   Enter the 4x4 adjacency matrix (0 or 1):
 *   0 1 1 1
 *   1 0 1 0
 *   1 1 0 1
 *   1 0 1 0
 *   Enter the number of colors (m): 3
 *
 * Sample Output:
 *   Graph Coloring Solution Exists:
 *   Node 0 -> Color 1
 *   Node 1 -> Color 2
 *   Node 2 -> Color 3
 *   Node 3 -> Color 2
 * ============================================================================
 */

public class GraphColoring {

    // Fixed number of nodes as specified in the problem statement (4 nodes).
    static final int V = 4;

    // Checks whether it is safe to assign color `c` to `node`.
    // Returns false if any adjacent node already has color `c`; otherwise true.
    public static boolean isSafe(int[][] graph, int[] colors, int node, int c) {
        // Check all 4 nodes to see if any neighbor of `node` already uses color `c`.
        for (int i = 0; i < V; i++) {
            // graph[node][i] == 1 means there is an edge between `node` and `i`.
            if (graph[node][i] == 1 && colors[i] == c) {
                return false;
            }
        }
        return true;
    }

    // Recursive Backtracking function to assign colors to nodes 0 through V - 1.
    // Returns true if a valid coloring is found, false otherwise.
    public static boolean solveGraphColoring(int[][] graph, int m, int[] colors, int node) {
        // Base case: all 4 nodes (0, 1, 2, 3) have been assigned valid colors.
        if (node == V) {
            return true;
        }

        // Try each color from 1 to m for the current `node`.
        for (int c = 1; c <= m; c++) {
            // Check if color `c` does not conflict with any already-colored neighbor.
            if (isSafe(graph, colors, node, c)) {
                // Assign color `c` to `node`.
                colors[node] = c;

                // Recursively attempt to color the next node (`node + 1`).
                if (solveGraphColoring(graph, m, colors, node + 1)) {
                    return true;
                }

                // BACKTRACK: Assigning color `c` did not lead to a full solution,
                // so uncolor `node` (reset to 0) and try the next color.
                colors[node] = 0;
            }
        }

        // No color from 1 to m could be assigned to `node`, so backtrack to previous node.
        return false;
    }

    // Prints the color assigned to each of the 4 nodes.
    public static void printSolution(int[] colors) {
        System.out.println("Graph Coloring Solution Exists:");
        for (int i = 0; i < V; i++) {
            System.out.println("Node " + i + " -> Color " + colors[i]);
        }
    }

    public static void main(String[] args) {
        // Scanner to read the adjacency matrix and number of colors from the user.
        Scanner sc = new Scanner(System.in);

        // 4x4 adjacency matrix representing the graph with 4 nodes.
        int[][] graph = new int[V][V];

        System.out.println("Enter the 4x4 adjacency matrix (0 or 1):");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        // Read the maximum number of colors allowed.
        System.out.print("Enter the number of colors (m): ");
        int m = sc.nextInt();

        if (m <= 0) {
            System.out.println("Number of colors must be at least 1.");
            sc.close();
            return;
        }

        // Array to store the color assigned to each node (0 means uncolored).
        int[] colors = new int[V];

        // Start backtracking from node 0.
        if (solveGraphColoring(graph, m, colors, 0)) {
            printSolution(colors);
        } else {
            System.out.println("No valid coloring exists using " + m + " color(s).");
        }

        // Close Scanner to free resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let V be the number of nodes (here V = 4) and m be the number of colors.
 *
 * 1. Best-case Time Complexity: O(V * m) (or O(V^2) to check edges)
 *    Explanation: If the first valid color tried at each node leads directly
 *    to a solution with no backtracking (e.g., m >= V or sparse graph), the
 *    recursion visits V nodes, and `isSafe` checks up to V neighbors at each
 *    node, taking O(V^2) time (constant O(1) since V = 4).
 *
 * 2. Average-case Time Complexity: O(m^V) (much smaller in practice due to pruning)
 *    Explanation: `isSafe` prunes conflicting colors early, so fewer than m
 *    branches are explored at each node on typical graphs. However, the
 *    theoretical bound remains exponential in V.
 *
 * 3. Worst-case Time Complexity: O(V * m^V) (which is O(m^4) for V = 4)
 *    Explanation: In the worst case (e.g., when no valid coloring exists and
 *    conflicts happen at the last node), each of the V nodes can try up to m
 *    colors, generating at most m^V states, with each `isSafe` check taking
 *    O(V) time.
 *
 * 4. Space Complexity: O(V) (constant O(1) for fixed V = 4)
 *    Explanation: Apart from the 4x4 input adjacency matrix, we use a `colors`
 *    array of size V and a recursion call stack of maximum depth V. Thus,
 *    auxiliary space complexity is O(V).
 * ============================================================================
 */
