import java.util.Scanner;

public class P06_Swaping_Matchine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Swaping
        System.out.println("Welcome to our Swaping Machine");
        System.out.print("Please Enter your 1st number: ");
        int myFirstNum = input.nextInt();
        System.out.print("Please Enter your 2nd number: ");
        int mySecondNum = input.nextInt();
        int swap = myFirstNum;
        myFirstNum = mySecondNum;
        mySecondNum = swap;
        System.out.println();
        System.out.println("your 1st number is " + myFirstNum);
        System.out.println("your 2nd number is " + mySecondNum);
    }
}
