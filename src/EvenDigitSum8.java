public class EvenDigitSum8 {
    public static int getEvenDigitSum(int number) {
        // Return -1 for invalid input
        if (number < 0) {
            return -1;
        }

        int sum = 0;

        // Loop through each digit
        while (number > 0) {   // while if loop
            int digit = number % 10;
            if (digit % 2 == 0) {
                sum += digit;
            }
            number /= 10;
        }

        return sum;
    }

    // Test the method
    public static void main(String[] args) {
        System.out.println(getEvenDigitSum(123456789));
        System.out.println(getEvenDigitSum(252));
        System.out.println(getEvenDigitSum(-22));
    }
}
