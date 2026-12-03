import java.util.Scanner;

public class P08_Ractangular_Area_Calculator {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Ractangular Area Calculator");
        System.out.print("Please enter your Length A: ");
        double a = input.nextDouble();
        System.out.print("Please enter your Width B: ");
        double b = input.nextDouble();
        System.out.print("Please enter your Width C: ");
        double c = input.nextDouble();
        System.out.print("Please enter your Length D: ");
        double d = input.nextDouble();

        double sum = a + b + c + d;
        System.out.println();
        System.out.println("your ractangle area is " + sum);
    }
}
