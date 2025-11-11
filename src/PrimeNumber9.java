import java.util.Scanner;

public class PrimeNumber9 {
    public static void main(String[] args) {
        Scanner pn = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num= pn.nextInt();
        boolean isPrime = true;
        if (num <= 1){
            isPrime = false;
        } else {
            int i = 2;
            while (i <= num / 2) { // check divisibility up to half the number
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
                i++;
            }
        }
        if (isPrime) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }

        pn.close();
    }
}
