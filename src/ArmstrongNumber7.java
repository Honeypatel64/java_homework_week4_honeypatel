import java.util.Scanner;

public class ArmstrongNumber7 {
    public static void main(String[] args) {
        Scanner an = new Scanner(System.in);
        System.out.println("Enter number: ");
        int num = an.nextInt();
        int armNumber = num;
        int reminder, result = 0;
        int digits = 0;
        int temp = num;
        while (temp !=0) {
            while (temp !=0) {
                temp /= 10;
                digits++;
            }
            temp = num;
            while (temp !=0){
                reminder = temp % 10;
                result += Math.pow(reminder, digits);
                temp /= 10;
            }
            if (result == armNumber) {
                System.out.println(armNumber + " is an Armstrong number.");
            } else {
                System.out.println(armNumber + " is not an Armstrong number.");
            }

            an.close();
        }
    }
}
