import java.util.Scanner;

public class Complex {
    private int real;
    private int img;

    // Constructor
    public Complex(int r, int i) {
        this.real = r;
        this.img = i;
    }

    // Instance method to add two complex numbers
    public Complex add(Complex other) {
        return new Complex(this.real + other.real, this.img + other.img);
    }

    // Method to display complex number
    public void display() {
        System.out.println("Result = " + real + " + i" + img);
    }

    public static void main(String[] args) {
        Complex c1 = new Complex(3, 5);
        Complex c2 = new Complex(8, 3);

        Complex c3 = c1.add(c2);  // Add using instance method
        c3.display();             // Display result
    }
}
