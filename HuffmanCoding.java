import java.util.Scanner;

/*
 * ============================================================================
 * Assignment 19: Huffman Coding using Greedy Approach
 * ============================================================================
 * Problem Statement:
 *   Implement Huffman Coding and generate prefix-free binary Huffman codes
 *   for a given set of characters and their frequencies.
 *
 * Step-by-Step Algorithm (Greedy Approach):
 *   1. Read `n` characters and their corresponding frequencies.
 *   2. Create a leaf `HuffmanNode` for each character and store all `n` nodes
 *      in an array `nodes[]`.
 *   3. Repeat (n - 1) times to build the Huffman Tree:
 *        a. Find the two active (non-null) nodes with the smallest frequencies:
 *           `min1` (smallest) and `min2` (second smallest).
 *        b. Create a new internal node with frequency = `nodes[min1].freq + nodes[min2].freq`,
 *           left child = `nodes[min1]`, and right child = `nodes[min2]`.
 *        c. Replace `nodes[min1]` with this new merged node and set `nodes[min2] = null`.
 *   4. The single remaining node in `nodes[]` is the root of the Huffman Tree.
 *   5. Traverse the tree recursively from the root:
 *        - Append "0" when moving to the left child.
 *        - Append "1" when moving to the right child.
 *        - When a leaf node (left == null && right == null) is reached, print
 *          its character and the accumulated binary code.
 *
 * Sample Input:
 *   Enter the number of characters:
 *   6
 *   Enter each character and its frequency (e.g., a 5):
 *   a 5
 *   b 9
 *   c 12
 *   d 13
 *   e 16
 *   f 45
 *
 * Sample Output:
 *   Huffman Codes:
 *   f : 0
 *   c : 100
 *   d : 101
 *   a : 1100
 *   b : 1101
 *   e : 111
 * ============================================================================
 */

public class HuffmanCoding {

    // Simple node class representing a character or an internal merged node in the Huffman Tree.
    static class HuffmanNode {
        char ch;
        int freq;
        HuffmanNode left;
        HuffmanNode right;

        // Constructor for leaf nodes.
        HuffmanNode(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
            this.left = null;
            this.right = null;
        }

        // Constructor for internal merged nodes.
        HuffmanNode(char ch, int freq, HuffmanNode left, HuffmanNode right) {
            this.ch = ch;
            this.freq = freq;
            this.left = left;
            this.right = right;
        }
    }

    // Recursively traverses the Huffman Tree and prints the binary code for each leaf character.
    public static void printCodes(HuffmanNode root, String code) {
        if (root == null) {
            return;
        }

        // A leaf node has no left or right child; print its character and Huffman code.
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " : " + code);
            return;
        }

        // Move left by appending '0' to the code, and right by appending '1'.
        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    // Builds the Huffman Tree using a greedy array scan and prints the generated codes.
    public static void buildHuffmanTree(char[] chars, int[] freqs, int n) {
        // Handle single-character input explicitly so it still gets a valid 1-bit code "0".
        if (n == 1) {
            System.out.println("Huffman Codes:");
            System.out.println(chars[0] + " : 0");
            return;
        }

        // Step 1: Create leaf nodes for all characters.
        HuffmanNode[] nodes = new HuffmanNode[n];
        for (int i = 0; i < n; i++) {
            nodes[i] = new HuffmanNode(chars[i], freqs[i]);
        }

        // Step 2: Merge the two smallest-frequency nodes (n - 1) times.
        for (int step = 0; step < n - 1; step++) {
            int min1 = -1;
            int min2 = -1;

            // Find the indices of the two smallest active (non-null) nodes.
            for (int i = 0; i < n; i++) {
                if (nodes[i] == null) {
                    continue;
                }

                if (min1 == -1 || nodes[i].freq < nodes[min1].freq) {
                    // Current node is smaller than min1, so old min1 becomes min2.
                    min2 = min1;
                    min1 = i;
                } else if (min2 == -1 || nodes[i].freq < nodes[min2].freq) {
                    // Current node is between min1 and min2.
                    min2 = i;
                }
            }

            // Create a new internal node combining the two smallest nodes.
            int combinedFreq = nodes[min1].freq + nodes[min2].freq;
            HuffmanNode merged = new HuffmanNode('-', combinedFreq, nodes[min1], nodes[min2]);

            // Store the merged node back at min1 and mark min2 as removed (null).
            nodes[min1] = merged;
            nodes[min2] = null;
        }

        // Step 3: Find the single remaining non-null node, which is the root.
        HuffmanNode root = null;
        for (int i = 0; i < n; i++) {
            if (nodes[i] != null) {
                root = nodes[i];
                break;
            }
        }

        // Step 4: Print all generated Huffman codes by traversing from the root.
        System.out.println("Huffman Codes:");
        printCodes(root, "");
    }

    public static void main(String[] args) {
        // Scanner to read characters and their frequencies from the user.
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of characters: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of characters must be positive.");
            sc.close();
            return;
        }

        char[] chars = new char[n];
        int[] freqs = new int[n];

        System.out.println("Enter each character and its frequency (e.g., a 5):");
        for (int i = 0; i < n; i++) {
            chars[i] = sc.next().charAt(0);
            freqs[i] = sc.nextInt();
        }

        // Build the Huffman Tree and display the codes.
        buildHuffmanTree(chars, freqs, n);

        // Close Scanner to free resources.
        sc.close();
    }
}

/*
 * ============================================================================
 * Time and Space Complexity Analysis
 * ============================================================================
 * Let n be the number of unique characters.
 *
 * 1. Best-case Time Complexity: O(n^2) (or O(n log n) using a Min-Heap)
 *    Explanation: In each of the (n - 1) merge steps, the inner loop scans the
 *    `nodes` array of size n to find the two minimum-frequency nodes, taking
 *    O(n) per step regardless of frequency values. Total time = (n - 1) * n
 *    = O(n^2).
 *
 * 2. Average-case Time Complexity: O(n^2) (or O(n log n) using a Min-Heap)
 *    Explanation: Building the tree always performs (n - 1) linear scans of
 *    size n, and printing the codes visits all (2n - 1) tree nodes in O(n)
 *    time. Thus average-case time is O(n^2).
 *
 * 3. Worst-case Time Complexity: O(n^2) (or O(n log n) using a Min-Heap)
 *    Explanation: Even when frequencies form a skewed tree (e.g., Fibonacci
 *    frequencies) of height (n - 1), building the tree takes O(n^2) and
 *    traversing the tree takes O(n) (with string concatenation taking up to
 *    O(n^2) in the worst skewed case). Overall worst-case time is O(n^2).
 *
 * 4. Space Complexity: O(n)
 *    Explanation: The Huffman Tree has exactly (2n - 1) nodes (n leaves and
 *    n - 1 internal nodes), stored using O(n) memory. The `nodes[]` array has
 *    size n, and the recursion stack for `printCodes` has height at most n.
 *    Hence, space complexity is O(n).
 * ============================================================================
 */
