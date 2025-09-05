import java.util.Scanner;

public class RecursiveBinarySearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input the size of the array
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Create and input the sorted array
        int[] array = new int[n];
        System.out.println("Enter " + n + " sorted numbers:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        // Input the target value to search for
        System.out.print("Enter the number to search for: ");
        int target = scanner.nextInt();

        // Perform recursive binary search
        int result = binarySearch(array, target, 0, n - 1);

        // Output the result
        if (result == -1) {
            System.out.println("Element not found in the array.");
        } else {
            System.out.println("Element found at index: " + result);
        }

        scanner.close();
    }

    // Recursive method to perform binary search
    public static int binarySearch(int[] array, int target, int left, int right) {
        // Base case: if the range is invalid
        if (left > right) {
            return -1; // Target not found
        }

        int mid = left + (right - left) / 2; // Calculate mid index

        // Check if the target is present at mid
        if (array[mid] == target) {
            return mid; // Target found
        }

        // If target is greater, search in the right half
        if (array[mid] < target) {
            return binarySearch(array, target, mid + 1, right);
        }
        // If target is smaller, search in the left half
        else {
            return binarySearch(array, target, left, mid - 1);
        }
    }
}