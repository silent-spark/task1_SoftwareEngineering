import java.util.Scanner;

public class ZakatCalculator
{
    public static double calculateZakat(double amount)
    {
        return amount * 0.025;
    }
    public static void main(String[] args)
     {
        Scanner input = new Scanner(System.in);
        System.out.println("--- Welcome to Zakat Calculator ---");

        System.out.print("Enter current Gold Price per gram (21k): ");
        double goldPrice = input.nextDouble();
        
        double nisab = goldPrice * 85;
        
        
        System.out.print("Please enter your total amount (EGP): ");
        double totalMoney = input.nextDouble();

        if (totalMoney >= nisab)
        {
            double zakat = calculateZakat(totalMoney);
            System.out.println("The amount reached the Nisab.");
            System.out.println("Zakat value to pay is: " + zakat + " EGP.");
        } 
        else
        {
            System.out.println("The amount is less than Nisab. No Zakat required.");
        }
        
        System.out.println("Thank you for using our service.");
        input.close();
    }
}
