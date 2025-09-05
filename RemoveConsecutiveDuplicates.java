import java.util.Arrays;

public class RemoveConsecutiveDuplicates {
    public static void main(String[] args) {
        int[] arrayWithDuplicates = {1, 1, 2, 3, 3, 4, 4, 4, 5, 5, 6, 6, 7};

        int[] uniqueArray = removeConsecutiveDuplicates(arrayWithDuplicates);

        System.out.println("Array with consecutive duplicates: " + Arrays.toString(arrayWithDuplicates));
        System.out.println("Array without consecutive duplicates: " + Arrays.toString(uniqueArray));
    }

    public static int[] removeConsecutiveDuplicates(int[] array) {
        if (array.length == 0) {
            return new int[0]; // Return an empty array if input is empty
        }

        // Create a temporary array to hold unique elements
        int[] tempArray = new int[array.length];
        int uniqueCount = 0;

        // Add the first element to the tempArray
        tempArray[uniqueCount++] = array[0];

        // Loop through the original array starting from the second element
        for (int i = 1; i < array.length; i++) {
            // If the current element is not the same as the last added element
            if (array[i] != array[i - 1]) {
                tempArray[uniqueCount++] = array[i]; // Add it to the tempArray
            }
        }

        // Create a new array of the exact size of unique elements
        int[] result = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            result[i] = tempArray[i];
        }

        return result;
    }
}