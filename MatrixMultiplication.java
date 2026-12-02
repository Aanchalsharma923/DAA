
import java.util.Scanner;

public class MatrixMultiplication {

    public static void main(String[] args) {

        // Create Scanner object to accept input from the user
        Scanner sc = new Scanner(System.in);

        // Accept the number of rows and columns of the first matrix
        System.out.println("Enter rows and columns of first matrix:");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        // Accept the number of rows and columns of the second matrix
        System.out.println("Enter rows and columns of second matrix:");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        // Matrix multiplication is possible only when
        // columns of first matrix = rows of second matrix
        if (c1 != r2) {

            System.out.println("Matrix multiplication is not possible.");

        } else {

            // Declare the first matrix with r1 rows and c1 columns
            int[][] A = new int[r1][c1];

            // Declare the second matrix with r2 rows and c2 columns
            int[][] B = new int[r2][c2];

            // Declare result matrix
            // Result will have r1 rows and c2 columns
            int[][] C = new int[r1][c2];

            // Accept elements of the first matrix
            System.out.println("Enter elements of first matrix:");

            for (int i = 0; i < r1; i++) {

                for (int j = 0; j < c1; j++) {

                    // Store each element in matrix A
                    A[i][j] = sc.nextInt();
                }
            }

            // Accept elements of the second matrix
            System.out.println("Enter elements of second matrix:");

            for (int i = 0; i < r2; i++) {

                for (int j = 0; j < c2; j++) {

                    // Store each element in matrix B
                    B[i][j] = sc.nextInt();
                }
            }

            // Perform matrix multiplication
            // Outer loop selects each row of first matrix
            for (int i = 0; i < r1; i++) {

                // Middle loop selects each column of second matrix
                for (int j = 0; j < c2; j++) {

                    // Initialize the result element with zero
                    C[i][j] = 0;

                    // Inner loop performs multiplication and addition
                    for (int k = 0; k < c1; k++) {

                        // Multiply corresponding elements
                        // and add the result to matrix C
                        C[i][j] = C[i][j] + A[i][k] * B[k][j];
                    }
                }
            }

            // Display the resultant matrix
            System.out.println("Resultant Matrix:");

            for (int i = 0; i < r1; i++) {

                for (int j = 0; j < c2; j++) {

                    // Print each element of the result matrix
                    System.out.print(C[i][j] + " ");
                }

                // Move to the next row
                System.out.println();
            }
        }

        // Close Scanner object
        sc.close();
    }
}
/*5. Time Complexity (TC)
There are three nested loops:
for (int i = 0; i < r1; i++)       // Rows of A
    for (int j = 0; j < c2; j++)   // Columns of B
        for (int k = 0; k < c1; k++) // Multiplication


For every element in the result matrix, we perform multiplication and addition across the common dimension.

General time complexity:
\[
O(r1 \times c2 \times c1)
\]

For square matrices of size n × n:
\[
\boxed{O(n^3)}
\]

Case	Time Complexity
Best	O(n³)
Average	O(n³)
Worst	O(n³)

All cases have the same complexity because the three loops execute the same number of iterations regardless of the input values.
6. Space Complexity (SC)
We create three matrices:
- Matrix A: \(r1 \times c1\)
- Matrix B: \(r2 \times c2\)
- Result matrix C: \(r1 \times c2\)
Total auxiliary storage for the matrices:
\[
O(r1c1+r2c2+r1c2)
\]

For square matrices of size n × n:
\[
\boxed{O(n^2)}
\]

If counting only extra space excluding the two input matrices, the result matrix requires \(O(n^2)\) space.*/