import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of subjects: ");
        int numSubjects = 0;

        try {
            numSubjects = Integer.parseInt(scanner.nextLine());
            if (numSubjects <= 0) {
                System.out.println("Invalid number of subjects! Exiting...");
                scanner.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a numeric value.");
            scanner.close();
            return;
        }

        int totalMarks = 0;

        // Loop to get valid marks input for each subject
        for (int i = 1; i <= numSubjects; i++) {
            int marks = -1;
            while (marks < 0 || marks > 100) {
                System.out.print("Enter marks for Subject " + i + " (0-100): ");
                String input = scanner.nextLine();

                try {
                    marks = Integer.parseInt(input);
                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks! Please enter values between 0-100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a numeric value.");
                }
            }
            totalMarks += marks;
        }

        double percentage = (totalMarks / (double) numSubjects);

        String result = (percentage >= 45) ? "Pass" : "Fail";
        String division = determineDivision(percentage);

        System.out.println("\n======= Student Result =======");
        System.out.println("Total Marks: " + totalMarks);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Result: " + result);
        if (!division.equals("N/A") && result.equals("Pass")) {
            System.out.println("Division: " + division);
        }

        scanner.close();
    }

    private static String determineDivision(double percentage) {
        if (percentage >= 80) {
            return "Distinction";
        } else if (percentage >= 70) {
            return "First Division";
        } else if (percentage >= 60) {
            return "Second Division";
        } else if (percentage >= 45) {
            return "Third Division";
        }
        return "N/A";
    }
}
