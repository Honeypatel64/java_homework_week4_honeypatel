import java.util.Scanner;

public class ReadingUserInputChallenge1 {
    public static void main(String[] args) {
        Scanner rps = new Scanner(System.in);   //scanner

        int count = 1;
        int sum = 0;

        while (count <= 10) {       //while loop
            System.out.println("Enter number #" + count + ":");

            if (rps.hasNextInt()) {
                int number = rps.nextInt();
                sum += number;
                count++;
            } else {
                System.out.println("Invalid Number");
            }

            rps.nextLine();
        }

        System.out.println("Sum of the 10 numbers = " + sum);
        rps.close(); // Close the scanner
    }
}
