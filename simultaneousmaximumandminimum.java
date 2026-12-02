
import java.util.Scanner;

public class MaxMin {

    // Class to store both maximum and minimum values
    static class Result {

        int max;
        int min;

        // Constructor initializes maximum and minimum
        Result(int max, int min) {

            this.max = max;
            this.min = min;
        }
    }


    // DIVIDE AND CONQUER FUNCTION
    // Finds maximum and minimum in the given array range
    static Result findMaxMin(int arr[], int low, int high) {

        // BASE CASE 1:
        // If there is only one element,
        // that element is both maximum and minimum.
        if (low == high) {

            return new Result(arr[low], arr[low]);
        }

        // BASE CASE 2:
        // If there are exactly two elements,
        // only one comparison is required.
        if (high == low + 1) {

            // Compare the two elements
            if (arr[low] > arr[high]) {

                return new Result(arr[low], arr[high]);

            } else {

                return new Result(arr[high], arr[low]);
            }
        }

        // DIVIDE:
        // Find the middle index of the array
        int mid = low + (high - low) / 2;

        // Recursively find maximum and minimum
        // in the left half
        Result left = findMaxMin(arr, low, mid);

        // Recursively find maximum and minimum
        // in the right half
        Result right = findMaxMin(arr, mid + 1, high);

        // COMBINE:
        // Compare maximum values from both halves
        int finalMax;

        if (left.max > right.max) {

            finalMax = left.max;

        } else {

            finalMax = right.max;
        }

        // Compare minimum values from both halves
        int finalMin;

        if (left.min < right.min) {

            finalMin = left.min;

        } else {

            finalMin = right.min;
        }

        // Return the final maximum and minimum
        // of the complete current subarray
        return new Result(finalMax, finalMin);
    }


    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Accept array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Create an integer array
        int arr[] = new int[n];

        // Accept array elements
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {

            // Store each element in the array
            arr[i] = sc.nextInt();
        }

        // Display original array
        System.out.println("\nOriginal Array:");

        for (int i = 0; i < n; i++) {

            System.out.print(arr[i] + " ");
        }

        // Call Divide and Conquer function
        // 0 represents the first index
        // n-1 represents the last index
        Result answer = findMaxMin(arr, 0, n - 1);

        // Display maximum element
        System.out.println("\n\nMaximum Element: " + answer.max);

        // Display minimum element
        System.out.println("Minimum Element: " + answer.min);

        // Close Scanner
        sc.close();
    }
}


/*
--------------------------------------------------
TIME COMPLEXITY (TC)
--------------------------------------------------

Best Case    = O(n)
Average Case = O(n)
Worst Case   = O(n)

REASON:

- The array is divided into two halves.
- Each half is processed recursively.
- Only two comparisons are required
  to combine the results of two halves.

Recurrence:

T(n) = 2T(n/2) + O(1)

Therefore:

TC = O(n)


--------------------------------------------------
SPACE COMPLEXITY (SC)
--------------------------------------------------

SC = O(log n)

REASON:

- Recursive function calls occupy stack memory.
- The array is divided into two halves at each level.
- Recursion depth is approximately log n.

No additional array is created.

--------------------------------------------------
*/
