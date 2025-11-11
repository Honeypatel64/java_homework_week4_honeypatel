public class SharedDigit10 {
    public static boolean hasSharedDigit(int num1, int num2) {
        if (num1 < 10 || num1 > 99 || num2 < 10 || num2 > 99) {   // range check
            return false;
        }

        // Extract digits
        int num1Tens = num1 / 10;
        int num1Ones = num1 % 10;
        int num2Tens = num2 / 10;
        int num2Ones = num2 % 10;

        // Check if any digit matches
        if (num1Tens == num2Tens || num1Tens == num2Ones ||
                num1Ones == num2Tens || num1Ones == num2Ones) {
            return true;
        }

        return false;
    }

    // Main method to test the function
    public static void main(String[] args) {
        System.out.println(hasSharedDigit(12, 23));
        System.out.println(hasSharedDigit(9, 99));  // out of range
        System.out.println(hasSharedDigit(15, 55));
        System.out.println(hasSharedDigit(12, 43));
    }
        }

