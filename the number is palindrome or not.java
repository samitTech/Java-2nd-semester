import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number or a word: ");
        String input = scanner.nextLine().trim();  // trim to remove leading/trailing spaces

        if (isPalindrome(input)) {
            System.out.println("\"" + input + "\" is a palindrome.");
        } else {
            System.out.println("\"" + input + "\" is not a palindrome.");
        }

        scanner.close();
    }

    public static boolean isPalindrome(String input) {
        // Remove non-alphanumeric characters and convert to lowercase
        String processedInput = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int left = 0, right = processedInput.length() - 1;

        while (left < right) {
            if (processedInput.charAt(left) != processedInput.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
