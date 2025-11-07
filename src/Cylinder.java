/**
 * CSC372 - Module 4 Critical Thinking
 * Creating an Abstract Class Shape
 * Clint Ledbetter
 * 25FD-CSC372-1: Programming II
 * Colorado State University Global 
 * Dr. Vanessa Cooper
 * November 2, 2025
 * 
 * This class represents a Cylinder shape and provides methods to calculate its volume and surface area.
 */
// Cylinder class that extends Shape and implements methods to calculate volume and surface area
public class Cylinder extends Shape {
	
	private double radius;
	private double height;
	// Constructor to initialize the radius and height of the cylinder
	public Cylinder(double radius, double height) {
		this.radius = radius;
		this.height = height;
	}
	// Calculate and return the volume of the cylinder
	@Override
	public double getVolume() {
		return Math.PI * Math.pow(radius, 2) * height;
	}
	// Calculate and return the surface area of the cylinder
	@Override
	public double getSurfaceArea() {
		return 2 * Math.PI * radius * (radius + height);
	}
	// Return a string representation of the cylinder's surface area and volume
	@Override
	public String toString() {
	    return "--CYLINDER--\n" +
	    		"     Radius: " + String.format("%.4f", radius) + "\n" +
	            "     Height: " + String.format("%.4f", height) + "\n" +
	           "Surface area: " + String.format("%.4f", getSurfaceArea()) + "\n" +
	           "      Volume: " + String.format("%.4f", getVolume()) + "\n";
	}
}  