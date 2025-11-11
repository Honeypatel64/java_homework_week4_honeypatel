public class SimpleCalculator15 {

    // Instance variables
    private double firstNumber;
    private double secondNumber;

    // Getter for firstNumber
    public double getFirstNumber() {
        return firstNumber;
    }

    // Getter for secondNumber
    public double getSecondNumber() {
        return secondNumber;
    }

    // Setter for firstNumber
    public void setFirstNumber(double firstNumber) {
        this.firstNumber = firstNumber;
    }

    // Setter for secondNumber
    public void setSecondNumber(double secondNumber) {
        this.secondNumber = secondNumber;
    }

    // Method to get addition result
    public double getAdditionResult() {
        return firstNumber + secondNumber;
    }

    // Method to get subtraction result
    public double getSubtractionResult() {
        return firstNumber - secondNumber;
    }

    // Method to get multiplication result
    public double getMultiplicationResult() {
        return firstNumber * secondNumber;
    }

    // Method to get division result
    public double getDivisionResult() {
        if (secondNumber == 0) {
            return 0;
        }
        return firstNumber / secondNumber;
    }

    // Main method to test SimpleCalculator
    public static void main(String[] args) {
        SimpleCalculator15 calculator = new SimpleCalculator15();

        calculator.setFirstNumber(5.0);
        calculator.setSecondNumber(4);
        System.out.println("add= " + calculator.getAdditionResult());
        System.out.println("subtract= " + calculator.getSubtractionResult());

        calculator.setFirstNumber(5.25);
        calculator.setSecondNumber(0);
        System.out.println("multiply= " + calculator.getMultiplicationResult());
        System.out.println("divide= " + calculator.getDivisionResult());
    }
}

