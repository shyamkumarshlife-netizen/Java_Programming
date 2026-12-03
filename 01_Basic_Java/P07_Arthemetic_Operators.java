import java.util.Scanner;

public class P07_Arthemetic_Operators {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter your 1st number: ");
        int firstNum = input.nextInt();
        System.out.print("Please enter your 2nd number: ");
        int secondNum = input.nextInt();
        int addiction = firstNum + secondNum;
        int subtraction = firstNum - secondNum;
        int multipliction = firstNum * secondNum;
        int division = firstNum / secondNum;
        int remaining = firstNum % secondNum;


        System.out.println();
        System.out.println("your addiction: " + addiction);
        System.out.println("your subtraction: " + subtraction);
        System.out.println("your multipliction: " + multipliction);
        System.out.println("your division: " + division);
        System.out.println("your remaining: " + remaining);

    }
}
