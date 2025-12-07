import java.util.Scanner;

/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FixedDepositNIB
{
    
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String choice = "yes";

        while (choice.equalsIgnoreCase("yes"))
         {

            System.out.print("Enter the deposit amount (min 1000): ");
            int P = scan.nextInt();

            System.out.print("Enter the annual interest rate (8 to 12): ");
            double annualRate = scan.nextDouble();

            System.out.print("Enter the duration in years (max 5): ");
            int years = scan.nextInt();
            
             if (P < 1000 || annualRate < 8 || annualRate > 12 || years > 5) {
                 
                System.out.println("Invalid input. Please follow the rules.");
                
            }
            else{
                
            

            int months = years * 12;
            double monthlyRate = (annualRate / 100) / 12;

        
            double A = P;
            for (int i = 0; i < months; i++) {
                A = A + (A * monthlyRate);
            }
            double feeRate= 0.005;
            double fee = A * feeRate;
            double finalAmount = A - fee;

        
            System.out.println("Principal: " + P);
            
            System.out.println("Annual Rate: " + annualRate);
                      
            System.out.println("Monthly Rate: " + monthlyRate); 
            System.out.println("Duration (years): " + years); 
            
            System.out.println("Months: " + months);
            
            System.out.println("Maturity Amount: " + A);
            System.out.println("Processing Fee Rate: " + feeRate + " (0.5%)");
            
            System.out.println("Processing Fee: " + fee);
            
            System.out.println("Final Amount: " + finalAmount);
        }
            System.out.print("Do you want to calculate another FD? (yes/no): ");
            choice = scan.next();

        }

        System.out.println("Thank you!");
    }
}

