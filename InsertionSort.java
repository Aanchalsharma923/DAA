
import java.util.Scanner;

public class InsertionSort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take the size of the array
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Take array elements from the user
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Variables to count comparisons and shifts
        int comparisons = 0;
        int shifts = 0;

        // Insertion Sort starts from the second element
        for (int i = 1; i < n; i++) {

            // Store the current element
            int key = arr[i];

            // Compare key with elements before it
            int j = i - 1;

            // Shift larger elements one position to the right
            while (j >= 0) {

                comparisons++; // Count each element comparison

                if (arr[j] > key) {

                    arr[j + 1] = arr[j]; // Shift element right
                    shifts++;

                    j--;
                } else {
                    break; // Stop if correct position is found
                }
            }

            // Insert key at its correct position
            arr[j + 1] = key;
        }

        // Display sorted array
        System.out.println("Sorted Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // Display total comparisons and shifts
        System.out.println("\nComparisons: " + comparisons);
        System.out.println("Shifts: " + shifts);

        sc.close();
    }
}

/*4. Complexity Analysis
Case	Input	Time Complexity
Best	Already sorted	O(n)
Average	Random order	O(n²)
Worst	Reverse sorted	O(n²)*/