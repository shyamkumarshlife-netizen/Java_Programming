import java.util.Scanner;

public class P04_StringInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Hello, please enter your name: ");
        String name = input.nextLine();
        System.out.println("Welcome " + name + " Good Morning");
    }
}
