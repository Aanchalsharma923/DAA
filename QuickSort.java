//Implement Quick Sort and analyze best-case and worst-case performance for different input arrangements.


import java.util.Scanner;

public class QuickSort {

    // This function selects a pivot and places it
    // at its correct position in the sorted array.
    // All smaller elements are placed on the left.
    // All greater elements are placed on the right.

    static int partition(int arr[], int low, int high) {

        // Select the last element as the pivot
        int pivot = arr[high];

        // i keeps track of the position where
        // the next smaller element should be placed.
        int i = low - 1;

        // Traverse the array from low to high-1
        for (int j = low; j < high; j++) {

            // Compare current element with the pivot
            if (arr[j] < pivot) {

                // Move i forward because we found
                // an element smaller than the pivot
                i++;

                // Swap arr[i] and arr[j]
                // This places the smaller element on the left
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place the pivot immediately after all smaller elements
        // Its final sorted position is i+1
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        // Return the final position of the pivot
        return i + 1;
    }


    // QUICK SORT FUNCTION
    // This function recursively sorts the left and right parts
    // of the array using the Divide and Conquer technique.

    static void quickSort(int arr[], int low, int high) {

        // BASE CONDITION:
        // Continue only if the subarray contains
        // at least two elements.
        if (low < high) {

            // Partition the array and get the pivot position
            int pi = partition(arr, low, high);

            // Recursively sort the elements
            // present before the pivot
            quickSort(arr, low, pi - 1);

            // Recursively sort the elements
            // present after the pivot
            quickSort(arr, pi + 1, high);
        }
    }


    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask user for the number of elements
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Create an array of size n
        int arr[] = new int[n];

        // Accept array elements from the user
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {

            // Store each input element in the array
            arr[i] = sc.nextInt();
        }

        // Display the original array
        System.out.println("Original Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // Call Quick Sort
        // low = 0 represents the first index
        // high = n-1 represents the last index
        quickSort(arr, 0, n - 1);

        // Display the sorted array
        System.out.println("\nSorted Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}


/*
TIME COMPLEXITY (TC):

Best Case: O(n log n)
- Pivot divides the array into two nearly equal halves.
- Each level performs O(n) partitioning work.
- There are approximately log n levels.

Average Case: O(n log n)
- Partitions are reasonably balanced on average.

Worst Case: O(n^2)
- Pivot is always the smallest or largest element.
- One partition contains n-1 elements.
- The other partition contains 0 elements.
- This creates approximately n levels of recursion.

SPACE COMPLEXITY (SC):

Best Case: O(log n)
- Recursive calls create a balanced recursion tree.

Average Case: O(log n)
- Expected recursion depth is logarithmic.

Worst Case: O(n)
- Recursive calls become unbalanced.
- Recursion depth can reach n.

Note:
The partitioning is performed in-place.
The space complexity above refers to the recursion stack.
*/





//Implement Quick Sort with different pivot-selection strategies and compare their performance.



import java.util.Scanner;
import java.util.Random;

public class QuickSortPivot {

    // Random object is used to generate random pivot positions
    static Random random = new Random();

    // Arrays to store performance statistics for each strategy
    // Index 0 = First pivot
    // Index 1 = Last pivot
    // Index 2 = Middle pivot
    // Index 3 = Random pivot
    static int[] comparisons = new int[4];
    static int[] swaps = new int[4];


    // Function to swap two elements in the array
    static void swap(int arr[], int i, int j, int type) {

        // Swap only if the two positions are different
        if (i != j) {

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            // Count the number of actual swaps
            swaps[type]++;
        }
    }


    // PARTITION FUNCTION
    // This function selects a pivot according to the strategy
    // and places it at its correct sorted position.
    static int partition(int arr[], int low, int high, int type) {

        int pivotIndex;

        // Select pivot according to the given strategy

        if (type == 0) {

            // Strategy 1: Select the first element as pivot
            pivotIndex = low;

        } else if (type == 1) {

            // Strategy 2: Select the last element as pivot
            pivotIndex = high;

        } else if (type == 2) {

            // Strategy 3: Select the middle element as pivot
            pivotIndex = low + (high - low) / 2;

        } else {

            // Strategy 4: Select a random element as pivot
            pivotIndex = low + random.nextInt(high - low + 1);
        }

        // Move the selected pivot to the last position
        // This allows us to use the Lomuto partition method
        swap(arr, pivotIndex, high, type);

        // Store the pivot value
        int pivot = arr[high];

        // i represents the boundary of elements
        // smaller than the pivot
        int i = low - 1;

        // Traverse the array except the pivot element
        for (int j = low; j < high; j++) {

            // Count each comparison with the pivot
            comparisons[type]++;

            // Check whether the current element is smaller
            // than the pivot
            if (arr[j] < pivot) {

                // Move the boundary forward
                i++;

                // Place the smaller element on the left side
                swap(arr, i, j, type);
            }
        }

        // Place the pivot in its correct sorted position
        swap(arr, i + 1, high, type);

        // Return the final position of the pivot
        return i + 1;
    }


    // QUICK SORT FUNCTION
    // Recursively sorts the left and right subarrays
    static void quickSort(int arr[], int low, int high, int type) {

        // Base condition:
        // Continue only when the subarray has at least two elements
        if (low < high) {

            // Partition the array and get the pivot's final position
            int pi = partition(arr, low, high, type);

            // Recursively sort the left subarray
            quickSort(arr, low, pi - 1, type);

            // Recursively sort the right subarray
            quickSort(arr, pi + 1, high, type);
        }
    }


    // Function to display an array
    static void display(int arr[]) {

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }


    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Accept the number of elements
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Create the original array
        int original[] = new int[n];

        // Accept array elements
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {

            original[i] = sc.nextInt();
        }

        // Display original array
        System.out.println("\nOriginal Array:");
        display(original);

        // Store names of all four pivot strategies
        String names[] = {
            "First Element Pivot",
            "Last Element Pivot",
            "Middle Element Pivot",
            "Random Element Pivot"
        };

        // Run Quick Sort separately for each strategy
        for (int type = 0; type < 4; type++) {

            // Create a copy of the original array
            // so every strategy receives the same input
            int arr[] = original.clone();

            // Reset comparison and swap counters
            comparisons[type] = 0;
            swaps[type] = 0;

            // Perform Quick Sort using the selected pivot strategy
            quickSort(arr, 0, n - 1, type);

            // Display strategy name
            System.out.println("\n" + names[type]);

            // Display sorted array
            System.out.print("Sorted Array: ");
            display(arr);

            // Display number of comparisons
            System.out.println("Comparisons: " + comparisons[type]);

            // Display number of swaps
            System.out.println("Swaps: " + swaps[type]);
        }

        // Display final performance comparison
        System.out.println("\n--- PERFORMANCE COMPARISON ---");

        System.out.printf("%-25s %-15s %-15s%n",
                "Pivot Strategy", "Comparisons", "Swaps");

        for (int i = 0; i < 4; i++) {

            System.out.printf("%-25s %-15d %-15d%n",
                    names[i], comparisons[i], swaps[i]);
        }

        // Close Scanner object
        sc.close();
    }
}


/*
TIME COMPLEXITY (TC):

1. FIRST ELEMENT PIVOT:
   Best Case    = O(n log n)
   Average Case = O(n log n)
   Worst Case   = O(n^2)

2. LAST ELEMENT PIVOT:
   Best Case    = O(n log n)
   Average Case = O(n log n)
   Worst Case   = O(n^2)

3. MIDDLE ELEMENT PIVOT:
   Best Case    = O(n log n)
   Average Case = O(n log n)
   Worst Case   = O(n^2)

4. RANDOM ELEMENT PIVOT:
   Expected TC  = O(n log n)
   Worst Case   = O(n^2)

NOTE:
The worst case occurs when the selected pivot repeatedly
creates highly unbalanced partitions.


SPACE COMPLEXITY (SC):

Best Case    = O(log n)
Average Case = O(log n)
Worst Case   = O(n)

Reason:
Quick Sort uses recursion, so function calls occupy
additional memory in the call stack.

The partitioning itself is performed in-place.
*/


