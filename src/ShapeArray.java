/**
 * CSC372 - Module 4 Critical Thinking
 * Creating an Abstract Class Shape
 * Clint Ledbetter
 * 25FD-CSC372-1: Programming II
 * Colorado State University Global 
 * Dr. Vanessa Cooper
 * November 2, 2025
 * 
 * This class creates an array of Shape objects (Sphere, Cylinder, Cone)
 * and prints their surface area and volume.
 */
// Define the abstract class Shape
public class ShapeArray {
	// Main method to create an array of Shape objects and print their details
	public static void main(String[] args) {
		// Create an array of Shape references
		Shape[] shapeArray = new Shape[3];
		shapeArray[0] = new Sphere(5);
		shapeArray[1] = new Cylinder(3, 7);
		shapeArray[2] = new Cone(4, 6);
		// Iterate through the array and print the details of each shape
		for (Shape shape : shapeArray) {
			System.out.println(shape.toString());
		}
	}
}  