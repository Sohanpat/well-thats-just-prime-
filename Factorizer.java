import java.util.ArrayList;

/**
 * A class that provides functionality to calculate prime factors of integers.
 */
public class Factorizer {
    
    /**
     * Calculates the prime factors of a given number.
     * 
     * @param number the integer to factorize
     * @return an ArrayList containing all prime factors of the number
     *         (returns empty list if number <= 1)
     */
    public ArrayList<Integer> primeFactors(int number) {
        ArrayList<Integer> factors = new ArrayList<>();
        
        // Return empty list for numbers <= 1
        if (number <= 1) {
            return factors;
        }
        
        // Divide by 2 until number is odd
        while (number % 2 == 0) {
            factors.add(2);
            number = number / 2;
        }
        
        // Check odd divisors starting from 3
        // Only need to check up to sqrt(number)
        for (int i = 3; i * i <= number; i += 2) {
            while (number % i == 0) {
                factors.add(i);
                number = number / i;
            }
        }
        
        // If number is still greater than 1, then it's a prime factor
        if (number > 1) {
            factors.add(number);
        }
        
        return factors;
    }
}
