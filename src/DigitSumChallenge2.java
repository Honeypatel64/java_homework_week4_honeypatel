public class DigitSumChallenge2 {
    public static int sumDigits(int number) {
        if (number < 10) {
            return -1;
        }

        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }

        return sum;
    }


    public static void main(String[] args) {   // main method
        System.out.println("sumDigits(125) = " + sumDigits(125));  // Expected 8
        System.out.println("sumDigits(8) = " + sumDigits(8));      // Expected -1
        System.out.println("sumDigits(-125) = " + sumDigits(-125));// Expected -1
        System.out.println("sumDigits(12345) = " + sumDigits(12345)); // Expected 11
        System.out.println("sumDigits(20) = " + sumDigits(20));    // Expected 1
    }
}
