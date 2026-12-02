
public class FibonacciComparison {

    // METHOD 1: FIBONACCI USING RECURSION

    static long fibonacciRecursive(int n) {

        // BASE CASE 1:
        // The 0th Fibonacci number is 0.
        if (n == 0) {
            return 0;
        }

        // BASE CASE 2:
        // The 1st Fibonacci number is 1.
        if (n == 1) {
            return 1;
        }

        // RECURSIVE CASE:
        // Calculate the current number by adding
        // the previous two Fibonacci numbers.
        //
        // This causes repeated calculations.
        return fibonacciRecursive(n - 1)
             + fibonacciRecursive(n - 2);
    }


    // METHOD 2: FIBONACCI USING DYNAMIC PROGRAMMING

    static long fibonacciDP(int n) {

        // Create an array to store previously
        // calculated Fibonacci numbers.
        long[] dp = new long[n + 1];

        // Initialize the base cases.
        dp[0] = 0;

        if (n >= 1) {
            dp[1] = 1;
        }

        // Calculate Fibonacci numbers from 2 to n.
        // Each result is stored in the DP array.
        for (int i = 2; i <= n; i++) {

            // Current number = previous two numbers.
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        // Return the final Fibonacci number.
        return dp[n];
    }


    // MAIN METHOD

    public static void main(String[] args) {

        int n = 40;

        // Fibonacci values using both approaches.
        long recursiveResult;
        long dpResult;

        // Measure recursive execution time.
        long startRecursive = System.nanoTime();

        recursiveResult = fibonacciRecursive(n);

        long endRecursive = System.nanoTime();

        // Calculate recursive execution time.
        long recursiveTime = endRecursive - startRecursive;


        // Measure Dynamic Programming execution time.
        long startDP = System.nanoTime();

        dpResult = fibonacciDP(n);

        long endDP = System.nanoTime();

        // Calculate DP execution time.
        long dpTime = endDP - startDP;


        // Display results.
        System.out.println("Fibonacci Number at position " + n);

        System.out.println("Using Recursion: " + recursiveResult);

        System.out.println("Using Dynamic Programming: " + dpResult);

        System.out.println("\nExecution Time Comparison:");

        System.out.println("Recursive Time: " + recursiveTime + " ns");

        System.out.println("DP Time: " + dpTime + " ns");
    }
}

/*
TIME AND SPACE COMPLEXITY:

1. RECURSIVE APPROACH:
   Time Complexity: O(2^n)
   - Each function call creates two more recursive calls.
   - Many Fibonacci values are calculated repeatedly.

   Space Complexity: O(n)
   - Recursive calls are stored in the call stack.
   - Maximum recursion depth is n.

2. DYNAMIC PROGRAMMING APPROACH:
   Time Complexity: O(n)
   - Each Fibonacci value is calculated only once.
   - The loop executes approximately n times.

   Space Complexity: O(n)
   - The DP array stores n+1 Fibonacci values.

CONCLUSION:
Dynamic Programming is significantly faster because it
avoids repeated calculations by storing previous results.
*/
