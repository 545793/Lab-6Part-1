import java.util.Scanner;
/**
 * Triangle class for Lab 6 Part 1
 * This class represents a triangle with a name, base, and height.
 * It provides methods to read input, write output, and calculate area.
 * I got an extention to the assignment Because I was sick
 * 
 * Author: Charita Sree Potluri
 * Date: 10-18-2025
 */

public class Triangle {
    // Instance variables
    private String name;
    private double base;
    private double height;

    /**
     * No-argument constructor.
     * Initializes name to "Unknown", base to 0.0, and height to 0.0.
     */
    public Triangle() {
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }

    /**
     * Constructor with parameters.
     * Initializes name, base, and height to given values.
     * 
     * @param inName The name of the triangle.
     * @param inBase the base of the triangle.
     * @param inHeight The height of the triangle.
     */
    public Triangle(String inName, double inBase, double inHeight) {
        name = inName;
        base = inBase;
        height = inHeight;
    }

    /**
     * Displays the triangle's details and area.
     */
    public void writeOutput() {
        System.out.printf("Triangle name is: %s\n", name);
        System.out.printf("Triangle base is: %.1f\n", base);
        System.out.printf("Triangle height is: %.1f\n", height);
        System.out.printf("Triangle area is: %.1f\n", getArea());
    }

    /**
     * Reads triangle details from the user.
     */
    public void readInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is the triangle's name: ");
        name = scanner.nextLine();
        System.out.print("What is the triangle's base: ");
        base = scanner.nextDouble();
        System.out.print("What is the triangle's height: ");
        height = scanner.nextDouble();
    }

    /**
     * Sets the triangle's name.
     * 
     * @param newName The new name of the triangle.
     */
    public void setName(String newName) {
        name = newName;
    }

    /**
     * Sets the triangle's base.
     * 
     * @param newBase The new base value.
     */
    public void setBase(double newBase) {
        base = newBase;
    }

    /**
     * Sets the triangle's height.
     * 
     * @param newHeight the new height value.
     */
    public void setHeight(double newHeight) {
        height = newHeight;
    }

    /**
     * Calculates and returns the area of the triangle.
     * 
     * @return The area of the triangle.
     */
    private double getArea() {
        return 0.5 * base * height;
    }
}