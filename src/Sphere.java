/**
 * CSC372 - Module 4 Critical Thinking
 * Creating an Abstract Class Shape
 * Clint Ledbetter
 * 25FD-CSC372-1: Programming II
 * Colorado State University Global 
 * Dr. Vanessa Cooper
 * November 2, 2025
 * 
 * This class represents a Sphere shape and provides methods to calculate its volume and surface area.
 */
// A class representing a Sphere, extending the abstract Shape class.
public class Sphere extends Shape {

	private double radius;
	
	// Constructor to initialize the radius of the sphere
	public Sphere(double radius) {
		this.radius = radius;
	}
	// Calculate and return the volume of the sphere
	@Override
	public double getVolume() {
		return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
	}
	// Calculate and return the surface area of the sphere
	@Override
	public double getSurfaceArea() {
		return 4 * Math.PI * Math.pow(radius, 2);
	}
	// Return a string representation of the sphere's surface area and volume		
	@Override
	public String toString() {
	    return "---SPHERE---\n" +
	    	   "      Radius: " + String.format("%.4f", radius) + "\n" +
	           "Surface area: " + String.format("%.4f", getSurfaceArea()) + "\n" +
	           "      Volume: " + String.format("%.4f", getVolume()) + "\n";
	}
}  