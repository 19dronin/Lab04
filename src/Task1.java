import java.util.Scanner;
public class Task1
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a price: ");
        double thePrice = input.nextDouble();
        double theTax = thePrice * 0.05;

        System.out.println("The Total Price with Tax is: " + (thePrice + theTax));

    }
}