import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2, num3;

        System.out.print("Enter first number: ");
        num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        num2 = sc.nextInt();

        System.out.print("Enter third number: ");
        num3 = sc.nextInt();

        if (num1 >= num2) {
            if (num1 >= num3) {
                System.out.println("Largest number = " + num1);
            } else {
                System.out.println("Largest number = " + num3);
            }
        } else {
            if (num2 >= num3) {
                System.out.println("Largest number = " + num2);
            } else {
                System.out.println("Largest number = " + num3);
            }
        }

        sc.close();
    }
}