class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    public static void main(String[] args) {
        Manager manager = new Manager("Birendra", 25);
        Developer developer = new Developer("Arjun", 45);

        
        System.out.println("=== Manager Info ===");
        manager.displayInfo();
        manager.work();
        manager.manage();

    
        System.out.println("\n=== Developer Info ===");
        developer.displayInfo();
        developer.work();
        developer.code();
    }
}


class Employee extends Person {
    String jobTitle;

    Employee(String name, int age, String jobTitle) {
        super(name, age);
        this.jobTitle = jobTitle;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Job Title: " + jobTitle);
    }

    void work() {
        System.out.println(name + " is working as a " + jobTitle + ".");
    }
}

class Manager extends Employee {
    Manager(String name, int age) {
        super(name, age, "Manager");
    }

    void manage() {
        System.out.println(name + " is managing the team.");
    }
}

class Developer extends Employee {
    Developer(String name, int age) {
        super(name, age, "Developer");
    }

    void code() {
        System.out.println(name + " is writing code.");
    }
}
