
import java.util.Scanner;

public class Factorial {

    // Function to calculate factorial using ITERATIVE approach
    static long iterativeFactorial(int n) {

        // Initialize factorial variable with 1
        // We use 1 because multiplying any number by 1
        // does not change its value
        long fact = 1;

        // Run a loop from 1 to n
        // Each iteration multiplies the current number with fact
        for (int i = 1; i <= n; i++) {

            // Calculate factorial by multiplying numbers
            fact = fact * i;
        }

        // Return the final factorial result
        return fact;
    }


    // Function to calculate factorial using RECURSIVE approach
    static long recursiveFactorial(int n) {

        // BASE CASE:
        // Factorial of 0 and 1 is always 1
        // This condition stops the recursive function calls
        if (n == 0 || n == 1) {

            return 1;
        }

        // RECURSIVE CASE:
        // Call the same function with n-1
        // Multiply the current number with the returned result
        return n * recursiveFactorial(n - 1);
    }


    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.print("Enter a number: ");

        int n = sc.nextInt();

        // Check whether the entered number is negative
        // Factorial is not defined for negative integers
        if (n < 0) {

            System.out.println("Factorial is not defined for negative numbers.");

        } else {

            // Call iterative factorial function
            long iterativeResult = iterativeFactorial(n);

            // Call recursive factorial function
            long recursiveResult = recursiveFactorial(n);

            // Display result of iterative approach
            System.out.println("Factorial using Iteration: " + iterativeResult);

            // Display result of recursive approach
            System.out.println("Factorial using Recursion: " + recursiveResult);
        }

        // Close Scanner object
        sc.close();
    }
}
/*4. Time Complexity (TC)
Approach	Time Complexity	Explanation
Iterative	O(n)	Loop executes n times.
Recursive	O(n)	Function calls itself n times approximately.

Best, Average and Worst Case:

For both approaches, the time complexity is O(n), because the number of operations grows linearly with the input.
5. Space Complexity (SC)
Approach	Space Complexity	Explanation
Iterative	O(1)	Uses a fixed number of variables.
Recursive	O(n)	Function calls occupy stack memory.

Why does recursion require O(n) space?

For factorial of 5, the function creates multiple calls:
factorial(5)
factorial(4)
factorial(3)
factorial(2)
factorial(1)


These calls remain in the call stack until the base case is reached and the results return.

Therefore, recursive factorial requires O(n) auxiliary space.*/