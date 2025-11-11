package carpet_cost_calculator;

public class Carpet {
        private double cost;

        // Constructor
        public Carpet(double cost) {
            this.cost = (cost < 0) ? 0 : cost;
        }

        // Getter for cost
        public double getCost() {
            return cost;
        }
    }


