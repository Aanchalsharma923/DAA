import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 20: Kruskal's Algorithm for Minimum Spanning Tree (MST)
 * ============================================================================
 * Problem Statement:
 *   Implement Kruskal's algorithm to find the Minimum Spanning Tree (MST) and
 *   its total minimum weight for a connected, undirected, weighted graph.
 *
 * Step-by-Step Algorithm (Greedy Approach + Union-Find):
 *   1. Read the number of vertices `V` and number of edges `E`, along with each
 *      edge's source, destination, and weight.
 *   2. Sort all `E` edges in ascending order of their weights (smallest weight first).
 *   3. Create a `parent[]` array of size `V` where each vertex is initially its
 *      own parent (`parent[i] = i`), representing V separate single-node trees.
 *   4. Initialize `edgeCount = 0` and `totalCost = 0`.
 *   5. Loop through the sorted edges one by one while `edgeCount < V - 1`:
 *        a. Find the root parents of both endpoints (`rootU = findParent(parent, u)`
 *           and `rootV = findParent(parent, v)`).
 *        b. If `rootU != rootV`, adding this edge will NOT form a cycle:
 *             - Include the edge in the MST and print it.
 *             - Add its weight to `totalCost` and increment `edgeCount`.
 *             - Merge the two sets (`unionSets(parent, rootU, rootV)`).
 *        c. If `rootU == rootV`, skip the edge because it would form a cycle.
 *   6. Print the Total Minimum Cost of the MST.
 *
 * Sample Input:
 *   Enter the number of vertices (V):
 *   4
 *   Enter the number of edges (E):
 *   5
 *   Enter each edge as (source destination weight):
 *   0 1 10
 *   0 2 6
 *   0 3 5
 *   1 3 15
 *   2 3 4
 *
 * Sample Output:
 *   Edges in the Minimum Spanning Tree:
 *   2 - 3  (Weight: 4)
 *   0 - 3  (Weight: 5)
 *   0 - 1  (Weight: 10)
 *   Total Minimum Cost of MST: 19
 * ============================================================================
 */

public class KruskalsMST {

    // Simple Edge class to store source vertex, destination vertex, and edge weight.
    static class Edge {
        int src;
        int dest;
        int weight;

        Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

    // Sorts the edges array in ascending order of weight using simple Bubble Sort.
    public static void sortEdgesByWeight(Edge[] edges, int E) {
        for (int i = 0; i < E - 1; i++) {
            for (int j = 0; j < E - i - 1; j++) {
                // Swap if the current edge is heavier than the next edge.
                if (edges[j].weight > edges[j + 1].weight) {
                    Edge temp = edges[j];
                    edges[j] = edges[j + 1];
                    edges[j + 1] = temp;
                }
            }
        }
    }

    // Finds the root representative of the set containing `vertex` (with path compression).
    public static int findParent(int[] parent, int vertex) {
        // If vertex is its own parent, it is the root of its set.
        if (parent[vertex] == vertex) {
            return vertex;
        }
        // Recursively find root and compress the path for faster future lookups.
        parent[vertex] = findParent(parent, parent[vertex]);
        return parent[vertex];
    }

    // Merges the two disjoint sets whose roots are `rootU` and `rootV`.
    public static void unionSets(int[] parent, int rootU, int rootV) {
        parent[rootV] = rootU;
    }

    // Builds and prints the Minimum Spanning Tree using Kruskal's greedy algorithm.
    public static void kruskalMST(Edge[] edges, int V, int E) {
        // Step 1: Sort all edges from smallest weight to largest weight.
        sortEdgesByWeight(edges, E);

        // Step 2: Initialize Disjoint Set (Union-Find) where each vertex is its own parent.
        int[] parent = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        int edgeCount = 0;
        int totalCost = 0;

        System.out.println("Edges in the Minimum Spanning Tree:");

        // Step 3: Pick the lightest edges one by one, skipping any that form a cycle.
        for (int i = 0; i < E && edgeCount < V - 1; i++) {
            Edge current = edges[i];

            // Find the set roots of both endpoints.
            int rootU = findParent(parent, current.src);
            int rootV = findParent(parent, current.dest);

            // If endpoints belong to different sets, including this edge creates no cycle.
            if (rootU != rootV) {
                System.out.println(current.src + " - " + current.dest + "  (Weight: " + current.weight + ")");
                totalCost = totalCost + current.weight;
                edgeCount++;

                // Merge the two sets into one connected component.
                unionSets(parent, rootU, rootV);
            }
        }

        // Verify that a spanning tree of (V - 1) edges was formed.
        if (edgeCount < V - 1) {
            System.out.println("Graph is disconnected. Full MST does not exist.");
        } else {
            System.out.println("Total Minimum Cost of MST: " + totalCost);
        }
    }

    public static void main(String[] args) {
        // Scanner to read vertices, edges, and weights from the user.
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of vertices (V): ");
        int V = sc.nextInt();

        System.out.println("Enter the number of edges (E): ");
        int E = sc.nextInt();

        if (V <= 0 || E < 0) {
            System.out.println("Invalid number of vertices or edges.");
            sc.close();
            return;
        }

        // Read all E edges from standard input.
        Edge[] edges = new Edge[E];
        System.out.println("Enter each edge as (source destination weight):");
        for (int i = 0; i < E; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int weight = sc.nextInt();
            edges[i] = new Edge(src, dest, weight);
        }

        // Run Kruskal's algorithm and display the MST.
        kruskalMST(edges, V, E);

        // Close Scanner to free resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let V be the number of vertices and E be the number of edges in the graph.
 *
 * 1. Best-case Time Complexity: O(E^2) (or O(E log E) with Merge/Quick Sort)
 *    Explanation: `sortEdgesByWeight` uses Bubble Sort, which performs E*(E-1)/2
 *    comparisons regardless of whether the edges are already sorted, taking
 *    O(E^2) time. Then the Union-Find loop takes O(E * alpha(V)) time.
 *
 * 2. Average-case Time Complexity: O(E^2) (or O(E log E) with Merge/Quick Sort)
 *    Explanation: Sorting the E edges dominates the runtime. Bubble Sort takes
 *    O(E^2) time, while each `findParent` and `unionSets` operation takes
 *    nearly constant amortized time O(alpha(V)) due to path compression.
 *
 * 3. Worst-case Time Complexity: O(E^2) (or O(E log E) with Merge/Quick Sort)
 *    Explanation: In the worst case, all E edges are scanned after sorting.
 *    With Bubble Sort, sorting takes O(E^2) time, and Union-Find takes
 *    O(E log V) in the worst case, so total time is O(E^2).
 *
 * 4. Space Complexity: O(V + E)
 *    Explanation: We store `E` Edge objects in `edges[]` (O(E) space) and the
 *    `parent[]` array of size `V` (O(V) space), plus up to O(V) recursion
 *    stack depth for `findParent`. Total space complexity is O(V + E).
 * ============================================================================
 */
