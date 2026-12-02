
import java.util.Scanner;

public class MergeSort {

    // Variable to count comparisons performed during merging
    static long comparisons = 0;

    // MERGE FUNCTION:
    // This function combines two already sorted subarrays
    // into one sorted subarray.
    //
    // First subarray: arr[left] to arr[mid]
    // Second subarray: arr[mid+1] to arr[right]

    static void merge(int arr[], int left, int mid, int right) {

        // Calculate the sizes of the two subarrays
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temporary arrays to store both halves
        int L[] = new int[n1];
        int R[] = new int[n2];

        // Copy elements from the original array
        // into the left temporary array
        for (int i = 0; i < n1; i++) {

            L[i] = arr[left + i];
        }

        // Copy elements from the original array
        // into the right temporary array
        for (int j = 0; j < n2; j++) {

            R[j] = arr[mid + 1 + j];
        }

        // i tracks the current element in the left array
        int i = 0;

        // j tracks the current element in the right array
        int j = 0;

        // k tracks the position in the original array
        int k = left;

        // Compare elements from both temporary arrays
        // and copy the smaller element into the original array
        while (i < n1 && j < n2) {

            // Count each comparison between two elements
            comparisons++;

            if (L[i] <= R[j]) {

                // If left element is smaller or equal,
                // copy it into the original array
                arr[k] = L[i];

                // Move to the next left element
                i++;

            } else {

                // Otherwise, copy the right element
                arr[k] = R[j];

                // Move to the next right element
                j++;
            }

            // Move to the next position in the original array
            k++;
        }

        // Copy any remaining elements from the left array
        // These elements are already sorted
        while (i < n1) {

            arr[k] = L[i];

            i++;
            k++;
        }

        // Copy any remaining elements from the right array
        while (j < n2) {

            arr[k] = R[j];

            j++;
            k++;
        }
    }


    // MERGE SORT FUNCTION:
    // This function divides the array into smaller halves
    // and recursively sorts each half.
    static void mergeSort(int arr[], int left, int right) {

        // BASE CONDITION:
        // If left is equal to or greater than right,
        // the subarray contains zero or one element.
        // Such an array is already sorted.
        if (left < right) {

            // Find the middle index of the array
            int mid = left + (right - left) / 2;

            // Recursively divide and sort the left half
            mergeSort(arr, left, mid);

            // Recursively divide and sort the right half
            mergeSort(arr, mid + 1, right);

            // Merge both sorted halves into one sorted array
            merge(arr, left, mid, right);
        }
    }


    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Accept the number of elements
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

        // Reset comparison counter before sorting
        comparisons = 0;

        // Record starting time in nanoseconds
        long startTime = System.nanoTime();

        // Call Merge Sort
        // 0 represents the first index
        // n-1 represents the last index
        mergeSort(arr, 0, n - 1);

        // Record ending time after sorting
        long endTime = System.nanoTime();

        // Calculate total execution time
        long executionTime = endTime - startTime;

        // Display the sorted array
        System.out.println("\n\nSorted Array:");

        for (int i = 0; i < n; i++) {

            System.out.print(arr[i] + " ");
        }

        // Display total comparisons performed
        System.out.println("\n\nTotal Comparisons: " + comparisons);

        // Display execution time in nanoseconds
        System.out.println("Execution Time: "
                + executionTime + " nanoseconds");

        sc.close();
    }
}


/*
--------------------------------------------------
TIME COMPLEXITY (TC)
--------------------------------------------------

Best Case    = O(n log n)
Average Case = O(n log n)
Worst Case   = O(n log n)

REASON:

1. The array is divided into two halves repeatedly.
2. This creates approximately log n levels.
3. At every level, merging processes all n elements.

Therefore:

TC = O(n log n)


--------------------------------------------------
SPACE COMPLEXITY (SC)
--------------------------------------------------

Auxiliary Space = O(n)

REASON:

1. Temporary arrays L[] and R[] are created
   during merging.
2. These temporary arrays require O(n) total
   additional storage at a time.
3. Recursive calls also use O(log n) stack space.

Total auxiliary space = O(n) + O(log n)

Therefore:

SC = O(n)


--------------------------------------------------
EXPERIMENTAL ANALYSIS
--------------------------------------------------

Run the program with different array sizes:

100, 500, 1000, 5000, 10000

Record the execution time and comparisons.

Compare the results with n log2(n).

This helps experimentally verify O(n log n).
--------------------------------------------------
*/
