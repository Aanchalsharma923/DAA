
import java.util.Scanner;

public class BinarySearch {

    // ITERATIVE BINARY SEARCH
    // This method searches for an element using a while loop.
    static int iterativeSearch(int arr[], int key) {

        // low represents the starting index of the search area
        int low = 0;

        // high represents the ending index of the search area
        int high = arr.length - 1;

        // Continue searching while the search area is valid
        while (low <= high) {

            // Find the middle index of the current search area
            // This formula avoids possible integer overflow
            int mid = low + (high - low) / 2;

            // Check whether the middle element is the required element
            if (arr[mid] == key) {

                // Return the index if the element is found
                return mid;
            }

            // If key is greater than middle element,
            // search only the right half of the array
            else if (arr[mid] < key) {

                // Move low to the element after mid
                low = mid + 1;
            }

            // If key is smaller than middle element,
            // search only the left half of the array
            else {

                // Move high to the element before mid
                high = mid - 1;
            }
        }

        // Return -1 if the element is not present
        return -1;
    }


    // RECURSIVE BINARY SEARCH
    // This method searches for an element by calling itself.
    static int recursiveSearch(int arr[], int low, int high, int key) {

        // BASE CASE:
        // If low becomes greater than high,
        // the search area is empty and element is not found
        if (low > high) {

            return -1;
        }

        // Calculate the middle index of the current search area
        int mid = low + (high - low) / 2;

        // Check whether the middle element is the required element
        if (arr[mid] == key) {

            // Return the index if the element is found
            return mid;
        }

        // If key is greater than the middle element,
        // recursively search the right half
        else if (arr[mid] < key) {

            return recursiveSearch(arr, mid + 1, high, key);
        }

        // If key is smaller than the middle element,
        // recursively search the left half
        else {

            return recursiveSearch(arr, low, mid - 1, key);
        }
    }


    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the size of the array
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Create an integer array of size n
        int arr[] = new int[n];

        // Accept array elements from the user
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {

            // Store each element in the array
            arr[i] = sc.nextInt();
        }

        // Sort the array using Bubble Sort
        // Binary Search requires the array to be sorted
        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                // Compare adjacent elements
                if (arr[j] > arr[j + 1]) {

                    // Swap elements if they are in the wrong order
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Display the sorted array
        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++) {

            System.out.print(arr[i] + " ");
        }

        // Accept the element that needs to be searched
        System.out.print("\nEnter element to search: ");
        int key = sc.nextInt();

        // Perform Binary Search using iterative approach
        int iterativeResult = iterativeSearch(arr, key);

        // Perform Binary Search using recursive approach
        int recursiveResult = recursiveSearch(arr, 0, n - 1, key);

        // Display iterative search result
        if (iterativeResult != -1) {

            System.out.println("Iterative Search: Element found at index "
                    + iterativeResult);

        } else {

            System.out.println("Iterative Search: Element not found");
        }

        // Display recursive search result
        if (recursiveResult != -1) {

            System.out.println("Recursive Search: Element found at index "
                    + recursiveResult);

        } else {

            System.out.println("Recursive Search: Element not found");
        }

        // Close Scanner object
        sc.close();
    }
}
/*5. Time Complexity (TC)
Binary Search reduces the search area by half in every iteration.
Case	Condition	Time Complexity
Best	Element found at middle	O(1)
Average	Element found after multiple divisions	O(log n)
Worst	Element found at last division or absent	O(log n)
6. Space Complexity (SC)
Approach	Space Complexity	Reason
Iterative	O(1)	Uses a fixed number of variables.
Recursive	O(log n)	Recursive calls occupy call stack memory.

The recursive approach requires additional memory because each function call remains in the call stack until it returns.*/