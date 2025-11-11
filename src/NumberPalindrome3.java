public class NumberPalindrome3 {
    public static boolean isPalindrome(int number) {
        int originalNumber = number; // Store original number
        int reverse = 0;

        number = Math.abs(number);

        while (number > 0) {
            int lastDigit = number % 10;
            reverse = reverse * 10 + lastDigit;
            number /= 10;
        }

        return reverse == Math.abs(originalNumber);
    }

    public static void main(String[] args) {    // main method
        System.out.println(isPalindrome(-1221)); // true
        System.out.println(isPalindrome(707));   // true
        System.out.println(isPalindrome(11212)); // false
    }
}
