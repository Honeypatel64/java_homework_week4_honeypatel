package cylinder;

public class Cylinder extends Circle{
        private double height;

        // Constructor
        public Cylinder(double radius, double height) {
            super(radius); // Call parent constructor
            this.height = (height < 0) ? 0 : height;
        }

        // Getter for height
        public double getHeight() {
            return height;
        }

        // Method
        public double getVolume() {
            return getArea() * height;
        }
    }


