
import java.util.Scanner;

public class KthSmallest {

    // PARTITION FUNCTION
    // Places the pivot at its correct sorted position.
    // Smaller elements are placed on the left.
    // Greater elements are placed on the right.

    static int partition(int arr[], int low, int high) {

        // Select the last element as the pivot
        int pivot = arr[high];

        // Tracks the position of smaller elements
        int i = low - 1;

        // Traverse the array except the pivot
        for (int j = low; j < high; j++) {

            // Check whether the current element
            // is smaller than the pivot
            if (arr[j] < pivot) {

                // Move the smaller element boundary forward
                i++;

                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place the pivot in its correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        // Return the final position of the pivot
        return i + 1;
    }


    // QUICKSELECT FUNCTION
    // Finds the kth smallest element without
    // completely sorting the array.

    static int quickSelect(int arr[], int low, int high, int k) {

        // Apply partitioning and get pivot position
        int pivotIndex = partition(arr, low, high);

        // If pivot position is equal to k-1,
        // we have found the kth smallest element.
        //
        // k-1 is used because array indexing starts from 0
        // but the value of k starts from 1.
        if (pivotIndex == k - 1) {

            return arr[pivotIndex];
        }

        // If pivot position is greater than k-1,
        // the required element is present on the left side.
        else if (pivotIndex > k - 1) {

            // Search only the left subarray
            return quickSelect(arr, low, pivotIndex - 1, k);
        }

        // If pivot position is smaller than k-1,
        // the required element is present on the right side.
        else {

            // Search only the right subarray
            return quickSelect(arr, pivotIndex + 1, high, k);
        }
    }


    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Accept the number of elements
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Create an integer array
        int arr[] = new int[n];

        // Accept array elements from the user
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

        // Accept the value of k
        System.out.print("\n\nEnter the value of k: ");
        int k = sc.nextInt();

        // Check whether k is within the valid range
        // Valid values are from 1 to n
        if (k < 1 || k > n) {

            System.out.println("Invalid value of k.");

        } else {

            // Call Quickselect to find kth smallest element
            int result = quickSelect(arr, 0, n - 1, k);

            // Display the answer
            System.out.println(k + "th Smallest Element: " + result);
        }

        // Close Scanner object
        sc.close();
    }
}


/*
--------------------------------------------------
TIME COMPLEXITY (TC)
--------------------------------------------------

Best Case    = O(n)
Average Case = O(n)
Worst Case   = O(n^2)

REASON:

Best Case:
The pivot divides the array such that the required
element is found immediately after partitioning.

Average Case:
Only one partition is processed at every step.
Expected work forms a linear series.

Worst Case:
The pivot repeatedly becomes the smallest or
largest element, producing highly unbalanced partitions.

Worst-case recurrence:
T(n) = T(n-1) + O(n)

Therefore:
Worst TC = O(n^2)


--------------------------------------------------
SPACE COMPLEXITY (SC)
--------------------------------------------------

Best Case    = O(1)
Average Case = O(log n)
Worst Case   = O(n)

REASON:

Best Case:
The answer is found after the first partition.
No recursive calls are needed.

Average Case:
Recursive calls have approximately logarithmic depth.

Worst Case:
Recursive calls may reach depth n.

Note:
Partitioning is performed in-place.
Space complexity refers to recursion stack memory.
--------------------------------------------------
*/
