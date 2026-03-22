import java.util.Scanner;

public class UserInfo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = getValidInput(scanner, "Enter your name: ");
        String address = getValidInput(scanner, "Enter your address: ");
        String phoneNumber = getValidPhoneNumber(scanner, "Enter your phone number: ");

        System.out.println("\n--- User Information ---");
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phoneNumber);

        scanner.close();
    }

    private static String getValidInput(Scanner scanner, String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    private static String getValidPhoneNumber(Scanner scanner, String prompt) {
        String phone;
        do {
            System.out.print(prompt);
            phone = scanner.nextLine().trim();
            if (!phone.matches("\\d{10}")) {
                System.out.println("Invalid phone number! Please enter a 10-digit number.");
            }
        } while (!phone.matches("\\d{10}"));
        return phone;
    }
}