import java.util.Scanner;

class Student {
    private String name, sem, id;
    private int roll;

    public void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        this.name = sc.nextLine();

        System.out.print("Enter roll number: ");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Enter a number: ");
            sc.next();
        }
        this.roll = sc.nextInt();
        sc.nextLine(); // Consume leftover newline

        System.out.print("Enter semester: ");
        this.sem = sc.nextLine();

        System.out.print("Enter ID: ");
        this.id = sc.nextLine();

        // Do NOT close sc here, because it closes System.in
        // sc.close();
    }

    public String getName() { return name; }
    public int getRoll() { return roll; }
    public String getSem() { return sem; }
    public String getID() { return id; }

    public static void main(String[] args) {
        Student s = new Student();
        s.getDetails();

        StudentHelper SH = new StudentHelper();
        SH.displayDetails(s);
    }
}

class StudentHelper {
    public void displayDetails(Student s) {
        System.out.println("\n===== Student Details =====");
        System.out.println("Name: " + s.getName());
        System.out.println("Roll No: " + s.getRoll());
        System.out.println("Semester: " + s.getSem());
        System.out.println("ID: " + s.getID());
    }
}
