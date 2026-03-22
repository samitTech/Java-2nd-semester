import java.util.Scanner;

public class PyramidCalculator {

    public static double volume(double base, double height) {
        return (1.0 / 3.0) * base * base * height;
    }

    public static double slantHeight(double base, double height) {
        return Math.sqrt(Math.pow(base / 2.0, 2) + Math.pow(height, 2));
    }

    public static double lateralSurfaceArea(double base, double height) {
        return 2 * base * slantHeight(base, height);
    }

    public static double totalSurfaceArea(double base, double height) {
        return (base * base) + lateralSurfaceArea(base, height);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Square Pyramid Calculator ---");
            System.out.println("1. Volume of Pyramid");
            System.out.println("2. Total Surface Area of Pyramid");
            System.out.println("3. Lateral Surface Area of Pyramid");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number between 1 and 4: ");
                scanner.next(); // consume invalid token
            }

            choice = scanner.nextInt();

            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter the base length of the pyramid: ");
                while (!scanner.hasNextDouble()) {
                    System.out.print("Invalid input. Please enter a number: ");
                    scanner.next();
                }
                double base = scanner.nextDouble();

                System.out.print("Enter the height of the pyramid: ");
                while (!scanner.hasNextDouble()) {
                    System.out.print("Invalid input. Please enter a number: ");
                    scanner.next();
                }
                double height = scanner.nextDouble();

                if (base <= 0 || height <= 0) {
                    System.out.println("Base and height must be positive numbers.");
                    continue;
                }

                switch (choice) {
                    case 1:
                        System.out.printf("Volume of the pyramid: %.2f cubic units\n", volume(base, height));
                        break;
                    case 2:
                        System.out.printf("Total Surface Area of the pyramid: %.2f square units\n", totalSurfaceArea(base, height));
                        break;
                    case 3:
                        System.out.printf("Lateral Surface Area of the pyramid: %.2f square units\n", lateralSurfaceArea(base, height));
                        break;
                }
            } else if (choice == 4) {
                System.out.println("Exiting the program. Thank you!");
            } else {
                System.out.println("Invalid choice. Please select a valid option.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
