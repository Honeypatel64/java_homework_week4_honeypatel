package cylinder;

public class Circle {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = (radius < 0) ? 0 : radius;
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Method to calculate area
    public double getArea() {
        return radius * radius * Math.PI;
    }


}
