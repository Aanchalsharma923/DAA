
import java.util.Scanner;

// Class for implementing Bubble Sort
public class BubbleSort {

    public static void main(String[] args) {

        // Scanner object is used to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the number of elements
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Create an integer array of size n
        int[] arr = new int[n];

        // Accept all array elements from the user
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {

            // Store each entered element in the array
            arr[i] = sc.nextInt();
        }

        // Variable to count the total number of comparisons
        int comparisons = 0;

        // Variable to count the total number of swaps
        int swaps = 0;

        // OUTER LOOP:
        // It controls the number of passes in Bubble Sort.
        // We need maximum n-1 passes to sort n elements.
        for (int i = 0; i < n - 1; i++) {

            // Initially assume that no swapping has happened
            boolean swapped = false;

            // INNER LOOP:
            // Compare adjacent elements of the array.
            // n-i-1 is used because the last i elements
            // are already sorted after i passes.
            for (int j = 0; j < n - i - 1; j++) {

                // Increase comparison count whenever
                // two adjacent array elements are compared
                comparisons++;

                // Check whether the current element
                // is greater than the next element
                if (arr[j] > arr[j + 1]) {

                    // Store the current element temporarily
                    int temp = arr[j];

                    // Move the next element to the current position
                    arr[j] = arr[j + 1];

                    // Place the temporary element in the next position
                    arr[j + 1] = temp;

                    // Increase the swap counter
                    swaps++;

                    // Mark that swapping has happened
                    swapped = true;
                }
            }

            // If no swapping happened in the entire pass,
            // the array is already sorted.
            // Therefore, stop the algorithm early.
            if (swapped == false) {
                break;
            }
        }

        // Display the sorted array
        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++) {

            // Print each sorted element
            System.out.print(arr[i] + " ");
        }

        // Display total number of comparisons
        System.out.println("\nTotal Comparisons: " + comparisons);

        // Display total number of swaps
        System.out.println("Total Swaps: " + swaps);

        // Close Scanner to release resources
        sc.close();
    }
}

/*4. Complexity Analysis
Case	Condition	Time
Best	Already sorted	O(n)
Average	Random elements	O(n²)
Worst	Reverse sorted	O(n²)*/