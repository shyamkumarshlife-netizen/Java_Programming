import java.util.Scanner;

public class P10_Interest_Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Welcome to out interest calculator\n");
        System.out.print("Please enter your Principle Amount: ");
        int principleAmount = input.nextInt();
        System.out.print("Please enter your Time Horizen in year: ");
        int months = input.nextInt();
        System.out.print("Now, please enter your Interest Rate: ");
        double interestRate = input.nextDouble();

        double interest = (principleAmount * months * interestRate)/ 100;
        System.out.println();
        System.out.println("Your Total Interest will be: "+ interest);
    }
}
