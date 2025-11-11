package carpet_cost_calculator;

public class Calculator {

    private Floor floor;
    private Carpet carpet;

    // Constructor
    public Calculator(Floor floor, Carpet carpet) {
        this.floor = floor;
        this.carpet = carpet;
    }

    // Method
    public double getTotalCost() {
        return floor.getArea() * carpet.getCost();
    }
}


