/**
 * CSC372 - Module 4 Critical Thinking
 * Creating an Abstract Class Shape
 * Clint Ledbetter
 * 25FD-CSC372-1: Programming II
 * Colorado State University Global 
 * Dr. Vanessa Cooper
 * November 2, 2025
 * 
 * This class represents a Cone shape and provides methods to calculate its volume and surface area.
 */
// Represents a 3D cone shape and provides methods to calculate its volume and surface area.
public class Cone extends Shape {
	
	private double radius;
	private double height;
	
	// Constructor to initialize the radius and height of the cone
	public Cone(double radius, double height) {
		this.radius = radius;
		this.height = height;
	}
	// Calculate and return the volume of the cone
	@Override
	public double getVolume() {
		return (1.0 / 3.0) * Math.PI * Math.pow(radius, 2) * height;
	}
	// Calculate and return the surface area of the cone
	@Override
	public double getSurfaceArea() {
		double slantHeight = Math.sqrt(Math.pow(radius, 2) + Math.pow(height, 2));
		return Math.PI * radius * (radius + slantHeight);
	}
	// Return a string representation of the cone's surface area and volume
	@Override
	public String toString() {
	    return "----CONE----\n" +
			   "      Radius: " + String.format("%.4f", radius) + "\n" +
			   "Slant Height: " + String.format("%.4f", height) + "\n" +
	           "Surface area: " + String.format("%.4f", getSurfaceArea()) + "\n" +
	           "      Volume: " + String.format("%.4f", getVolume()) + "\n";
	}
}  