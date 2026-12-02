
import java.util.Scanner;

public class MajorityElement {

    // ------------------------------------------------
    // APPROACH 1: SIMPLE COUNTING APPROACH
    // ------------------------------------------------

    // This method checks the frequency of every element.
    // If an element appears more than n/2 times,
    // it is returned as the majority element.

    static int countingApproach(int arr[], int n) {

        // Outer loop selects one element at a time
        for (int i = 0; i < n; i++) {

            // Initialize frequency of the current element
            int count = 0;

            // Inner loop counts how many times
            // the selected element appears in the array
            for (int j = 0; j < n; j++) {

                // Check whether both elements are equal
                if (arr[i] == arr[j]) {

                    // Increase frequency if they are equal
                    count++;
                }
            }

            // Check whether the frequency is greater than n/2
            if (count > n / 2) {

                // Return the majority element
                return arr[i];
            }
        }

        // Return -1 if no majority element exists
        return -1;
    }


    // ------------------------------------------------
    // APPROACH 2: DIVIDE AND CONQUER
    // ------------------------------------------------

    // This function recursively divides the array
    // and finds a majority candidate in each half.

    static int divideAndConquer(int arr[], int low, int high) {

        // BASE CASE:
        // If only one element is present,
        // that element is the majority of its subarray.
        if (low == high) {

            return arr[low];
        }

        // Find the middle index
        int mid = low + (high - low) / 2;

        // Recursively find the majority candidate
        // in the left half of the array
        int leftMajority = divideAndConquer(arr, low, mid);

        // Recursively find the majority candidate
        // in the right half of the array
        int rightMajority = divideAndConquer(arr, mid + 1, high);

        // If both halves return the same candidate,
        // that candidate is the majority of the combined
        // subarray if it is a valid majority.
        if (leftMajority == rightMajority) {

            return leftMajority;
        }

        // Count occurrences of the left candidate
        // in the complete current subarray
        int leftCount = 0;

        for (int i = low; i <= high; i++) {

            if (arr[i] == leftMajority) {

                leftCount++;
            }
        }

        // Count occurrences of the right candidate
        // in the complete current subarray
        int rightCount = 0;

        for (int i = low; i <= high; i++) {

            if (arr[i] == rightMajority) {

                rightCount++;
            }
        }

        // Calculate the size of the current subarray
        int size = high - low + 1;

        // Check whether the left candidate appears
        // more than half the time in this subarray
        if (leftCount > size / 2) {

            return leftMajority;
        }

        // Check whether the right candidate appears
        // more than half the time in this subarray
        if (rightCount > size / 2) {

            return rightMajority;
        }

        // If neither candidate is a majority,
        // return -1 to indicate no majority element
        return -1;
    }


    // ------------------------------------------------
    // MAIN FUNCTION
    // ------------------------------------------------

    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Create an array of size n
        int arr[] = new int[n];

        // Accept array elements from the user
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {

            // Store each element in the array
            arr[i] = sc.nextInt();
        }

        // Display the original array
        System.out.println("\nOriginal Array:");

        for (int i = 0; i < n; i++) {

            System.out.print(arr[i] + " ");
        }

        // Call the simple counting approach
        int countingResult = countingApproach(arr, n);

        // Call the Divide and Conquer approach
        int divideResult = divideAndConquer(arr, 0, n - 1);

        // Verify the Divide and Conquer candidate
        // against the entire original array.
        // This is necessary because a candidate returned
        // from recursive subarrays may not be a true
        // majority of the complete array.

        if (divideResult != -1) {

            int count = 0;

            // Count occurrences of the returned candidate
            for (int i = 0; i < n; i++) {

                if (arr[i] == divideResult) {

                    count++;
                }
            }

            // Reject the candidate if it is not a true majority
            if (count <= n / 2) {

                divideResult = -1;
            }
        }

        // Display the result of the counting approach
        if (countingResult != -1) {

            System.out.println("\nMajority Element (Counting): "
                    + countingResult);

        } else {

            System.out.println("\nNo Majority Element (Counting)");
        }

        // Display the result of Divide and Conquer
        if (divideResult != -1) {

            System.out.println("Majority Element (Divide and Conquer): "
                    + divideResult);

        } else {

            System.out.println("No Majority Element (Divide and Conquer)");
        }

        // Close Scanner object
        sc.close();
    }
}


/*
--------------------------------------------------
TIME COMPLEXITY (TC)
--------------------------------------------------

1. SIMPLE COUNTING APPROACH:

Best Case    = O(n^2)
Average Case = O(n^2)
Worst Case   = O(n^2)

Reason:
- Outer loop runs n times.
- Inner loop also runs n times.
- Total comparisons = n * n.

Therefore TC = O(n^2).


2. DIVIDE AND CONQUER:

Best Case    = O(n log n)
Average Case = O(n log n)
Worst Case   = O(n log n)

Reason:
- Array is divided into two halves.
- Each half is solved recursively.
- Counting candidates during merging takes O(n)
  work per recursion level.
- There are O(log n) levels.

Recurrence:
T(n) = 2T(n/2) + O(n)

Therefore TC = O(n log n).


--------------------------------------------------
SPACE COMPLEXITY (SC)
--------------------------------------------------

1. SIMPLE COUNTING:

SC = O(1)

Reason:
Only a fixed number of extra variables are used.

2. DIVIDE AND CONQUER:

SC = O(log n)

Reason:
Recursive function calls occupy the call stack.
The recursion depth is approximately log n.

--------------------------------------------------
*/
