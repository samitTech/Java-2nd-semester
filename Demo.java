// This is an INNER CLASS (no 'public' keyword)
class Student {
    private String name;
    private int grade;
    private double gpa;
    
    // Constructor
    public Student(String name, int grade, double gpa) {
        this.name = name;
        this.grade = grade;
        this.gpa = gpa;
    }
    
    // Methods
    public void study() {
        System.out.println(name + " is studying hard!");
    }
    
    public void showDetails() {
        System.out.printf("%s (Grade %d): GPA = %.2f%n", name, grade, gpa);
    }
    
    public String getName() {
        return name;
    }
    
    public boolean isHonorStudent() {
        return gpa >= 3.5;
    }
}

// Another inner class
class Teacher {
    private String subject;
    
    public Teacher(String subject) {
        this.subject = subject;
    }
    
    public void teach(Student student) {
        System.out.println("Teacher teaching " + student.getName() + " " + subject);
    }
}

// MAIN CLASS (must be PUBLIC and match filename)
public class Demo {
    public static void main(String[] args) {
        System.out.println("=== SINGLE FILE CLASS DEMO ===\n");
        
        // Create Student objects
        Student student1 = new Student("Alice", 10, 3.8);
        Student student2 = new Student("Bob", 10, 3.2);
        
        // Create Teacher object
        Teacher mathTeacher = new Teacher("Math");
        
        // Access methods from Student class
        student1.showDetails();
        student1.study();
        
        System.out.println("Is Alice an honor student? " + student1.isHonorStudent());
        
        // Teacher teaches Student (cross-class access!)
        mathTeacher.teach(student1);
        mathTeacher.teach(student2);
        
        student2.showDetails();
        
        System.out.println("\n=== DEMO COMPLETE ===");
    }
}