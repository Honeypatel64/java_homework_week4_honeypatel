public class Point {
        // Instance variables
        private int x;
        private int y;

        // No-arg constructor
        public Point() {
            this.x = 0;
            this.y = 0;
        }

        // Constructor with parameters
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        // Getter for x
        public int getX() {
            return x;
        }

        // Getter for y
        public int getY() {
            return y;
        }

        // Setter for x
        public void setX(int x) {
            this.x = x;
        }

        // Setter for y
        public void setY(int y) {
            this.y = y;
        }

        public double distance() {
            return distance(0, 0);
        }

        public double distance(int x, int y) {
            int deltaX = this.x - x;
            int deltaY = this.y - y;
            return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
        }

        public double distance(java.awt.Point another) {
            return distance(another.x, another.y);
        }

        public static void main(String[] args) {  // main method
            java.awt.Point first = new java.awt.Point(6, 5);
            java.awt.Point second = new java.awt.Point(3, 1);

            System.out.println("distance(0,0)= " + first.distance(0,0));
            System.out.println("distance(second)= " + first.distance(second));
            System.out.println("distance(2,2)= " + first.distance(2, 2));

            java.awt.Point point = new java.awt.Point();
            System.out.println("distance()= " + point.distance(0,0));
        }
    }

