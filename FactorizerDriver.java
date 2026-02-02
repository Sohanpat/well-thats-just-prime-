import java.util.ArrayList;
import java.util.Scanner;

/**
 * Driver program to demonstrate the Factorizer class.
 */
public class FactorizerDriver {
    
    public static void main(String[] args) {
        Factorizer factorizer = new Factorizer();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Prime Factorization Calculator ===");
        System.out.println();
        
        // Demonstrate with hardcoded examples
        System.out.println("Example outputs:");
        demonstrateFactorization(factorizer, 0);
        demonstrateFactorization(factorizer, 1);
        demonstrateFactorization(factorizer, 9);
        demonstrateFactorization(factorizer, 10);
        demonstrateFactorization(factorizer, 100);
        demonstrateFactorization(factorizer, 35);
        demonstrateFactorization(factorizer, 24);
        demonstrateFactorization(factorizer, 17);
        
        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println();
        
        // Interactive mode
        boolean continueRunning = true;
        while (continueRunning) {
            System.out.print("Enter a number to factorize (or -1 to quit): ");
            
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                
                if (number == -1) {
                    continueRunning = false;
                    System.out.println("Goodbye!");
                } else {
                    demonstrateFactorization(factorizer, number);
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next(); // Clear invalid input
            }
        }
        
        scanner.close();
    }
    
    /**
     * Helper method to demonstrate factorization of a number.
     */
    private static void demonstrateFactorization(Factorizer factorizer, int number) {
        ArrayList<Integer> factors = factorizer.primeFactors(number);
        System.out.println("primeFactors(" + number + ") = " + factors);
        
        // Show the multiplication if there are factors
        if (!factors.isEmpty()) {
            System.out.print("  Verification: " + number + " = ");
            for (int i = 0; i < factors.size(); i++) {
                System.out.print(factors.get(i));
                if (i < factors.size() - 1) {
                    System.out.print(" × ");
                }
            }
            System.out.println();
        }
    }
}
