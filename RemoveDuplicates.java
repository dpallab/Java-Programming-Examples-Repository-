import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arrayWithDuplicates = {1, 2, 3, 4, 2, 5, 3, 6, 1};

        int[] uniqueArray = removeDuplicates(arrayWithDuplicates);

        System.out.println("Array with duplicates: " + Arrays.toString(arrayWithDuplicates));
        System.out.println("Array without duplicates: " + Arrays.toString(uniqueArray));
    }

    public static int[] removeDuplicates(int[] array) {
        // Create a new array to hold unique elements
        int[] tempArray = new int[array.length];
        int uniqueCount = 0;

        // Loop through the original array
        for (int i = 0; i < array.length; i++) {
            boolean isDuplicate = false;

            // Check if the current element is already in the tempArray
            for (int j = 0; j < uniqueCount; j++) {
                if (array[i] == tempArray[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            // If it's not a duplicate, add it to the tempArray
            if (!isDuplicate) {
                tempArray[uniqueCount] = array[i];
                uniqueCount++;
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