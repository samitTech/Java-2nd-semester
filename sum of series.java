import java.util.Scanner;

public class SumOfSquaresSeries {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input validation for positive integer n
        int n;
        while (true) {
            System.out.print("Enter the number of terms (n): ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n > 0) break;
                else System.out.println("Please enter a positive integer.");
            } else {
                System.out.println("Invalid input! Please enter a numeric value.");
                scanner.next(); // Clear invalid input
            }
        }

        int sum = 0;

        System.out.print("The series is: ");
        for (int i = 1; i <= n; i++) {
            int square = i * i;
            System.out.print(square);

            sum += square;

            if (i < n) {
                System.out.print(" + ");
            }
        }

        System.out.println("\nSum of the series: " + sum);
        System.out.printf("Calculated directly using formula: %d\n", sumOfSquaresFormula(n));

        scanner.close();
    }

    // Calculates sum of squares using formula n(n+1)(2n+1)/6
    private static int sumOfSquaresFormula(int n) {
        return (n * (n + 1) * (2 * n + 1)) / 6;
    }
}