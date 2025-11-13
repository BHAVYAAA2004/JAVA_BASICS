import java.util.*;
public class MATRIXKEYSEARCH {
    public static void displayMatrix(int[][] matrix, int rows, int cols) {
        System.out.println("\nMatrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
    public static void searchKey(int[][] matrix, int rows, int cols, int key) {
        boolean found = false;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == key) {
                    System.out.println("Key " + key + " found at position (" + i + ", " + j + ")");
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Key " + key + " not found in the matrix.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows (n): ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns (m): ");
        int cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        displayMatrix(matrix, rows, cols);
        System.out.print("\nEnter key to search: ");
        int key = sc.nextInt();
        searchKey(matrix, rows, cols, key);
        sc.close();
    }
}

