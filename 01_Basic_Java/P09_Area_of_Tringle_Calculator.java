import java.util.Scanner;

public class P09_Area_of_Tringle_Calculator {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Find your Area of Tringle Calculator");
        System.out.print("Please enter your Tringle Base in cm: ");
        double base = input.nextDouble();
        System.out.print("Now, Please enter your Tringle height in cm: ");
        double height = input.nextDouble();
        System.out.println();

        double area = (base * height) * 1/2;
        System.out.println("Your area of Tringle is: "+ area + "cm2");
    }
}
