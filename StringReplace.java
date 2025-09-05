import java.util.Scanner;

public class StringReplace {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input the original string
        System.out.print("Enter the original string: ");
        String originalString = scanner.nextLine();

        // Input the substring to be replaced
        System.out.print("Enter the substring to replace: ");
        String oldSubstring = scanner.nextLine();

        // Input the new substring
        System.out.print("Enter the new substring: ");
        String newSubstring = scanner.nextLine();

        // Perform the replacement
        String modifiedString = replaceSubstring(originalString, oldSubstring, newSubstring);

        // Output the result
        System.out.println("Modified string: " + modifiedString);

        scanner.close();
    }

    // Method to replace a substring with a new substring
    public static String replaceSubstring(String original, String oldSubstring, String newSubstring) {
        StringBuilder result = new StringBuilder(); // To store the modified string
        int originalLength = original.length();
        int oldSubstringLength = oldSubstring.length();
        int i = 0;

        while (i < originalLength) {
            // Check if the oldSubstring matches the current position
            if (i <= originalLength - oldSubstringLength && original.substring(i, i + oldSubstringLength).equals(oldSubstring)) {
                result.append(newSubstring); // Append the new substring
                i += oldSubstringLength; // Move the index forward by the length of the old substring
            } else {
                result.append(original.charAt(i)); // Append the current character
                i++; // Move to the next character
            }
        }

        return result.toString(); // Convert StringBuilder to String and return
    }
}