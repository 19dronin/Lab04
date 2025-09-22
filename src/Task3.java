public class Task3
{
    public static void main(String[] args)
    {
        double initialBalance = 5000;
        double interestRate = 0.17;
        double firstMonth = initialBalance * interestRate;
        double totalFirst = firstMonth + initialBalance;
        double secondMonth = totalFirst * interestRate;
        double totalSecond = secondMonth + totalFirst;

        System.out.println("Initial Balance Credit Card Balance: " + initialBalance);
        System.out.println("Credit Card Interest Rate: ");
        System.out.println("Balance after one month: " + totalFirst);
        System.out.println("Balance after two months: " + totalSecond );

    }
}
