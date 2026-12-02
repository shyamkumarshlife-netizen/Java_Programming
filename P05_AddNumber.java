import java.util.Scanner;

public class P05_AddNumber {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("Welcome to our small calculator");
            System.out.println();
            System.out.print("Enter your 1st number: ");
            int firstNumber = input.nextInt();
            System.out.print("Please enter your 2nd number: ");
            int secondNumber = input.nextInt();
            int answer = firstNumber + secondNumber;
            System.out.println("This is your answer: " + answer);
    }
}
