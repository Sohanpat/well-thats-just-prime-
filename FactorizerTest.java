import java.util.ArrayList;
import java.util.Arrays;

/**
 * Unit tests for the Factorizer class.
 */
public class FactorizerTest {
    
    private static int testsPassed = 0;
    private static int testsFailed = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Running Factorizer Unit Tests ===");
        System.out.println();
        
        // Test edge cases
        testEdgeCases();
        
        // Test small primes
        testSmallPrimes();
        
        // Test composite numbers
        testCompositeNumbers();
        
        // Test powers of primes
        testPowersOfPrimes();
        
        // Test larger numbers
        testLargerNumbers();
        
        // Test numbers from the problem statement
        testProblemExamples();
        
        // Print summary
        System.out.println();
        System.out.println("=== Test Summary ===");
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + testsFailed);
        System.out.println("Total Tests: " + (testsPassed + testsFailed));
        
        if (testsFailed == 0) {
            System.out.println("✓ All tests passed!");
        } else {
            System.out.println("✗ Some tests failed.");
        }
    }
    
    /**
     * Test edge cases (numbers <= 1)
     */
    private static void testEdgeCases() {
        System.out.println("Testing Edge Cases:");
        
        Factorizer factorizer = new Factorizer();
        
        // Test 0
        testCase(factorizer, 0, new ArrayList<>());
        
        // Test 1
        testCase(factorizer, 1, new ArrayList<>());
        
        // Test negative numbers
        testCase(factorizer, -5, new ArrayList<>());
        testCase(factorizer, -100, new ArrayList<>());
        
        System.out.println();
    }
    
    /**
     * Test small prime numbers
     */
    private static void testSmallPrimes() {
        System.out.println("Testing Small Prime Numbers:");
        
        Factorizer factorizer = new Factorizer();
        
        testCase(factorizer, 2, createList(2));
        testCase(factorizer, 3, createList(3));
        testCase(factorizer, 5, createList(5));
        testCase(factorizer, 7, createList(7));
        testCase(factorizer, 11, createList(11));
        testCase(factorizer, 13, createList(13));
        testCase(factorizer, 17, createList(17));
        testCase(factorizer, 19, createList(19));
        testCase(factorizer, 23, createList(23));
        
        System.out.println();
    }
    
    /**
     * Test composite numbers with multiple different prime factors
     */
    private static void testCompositeNumbers() {
        System.out.println("Testing Composite Numbers:");
        
        Factorizer factorizer = new Factorizer();
        
        // 6 = 2 × 3
        testCase(factorizer, 6, createList(2, 3));
        
        // 10 = 2 × 5
        testCase(factorizer, 10, createList(2, 5));
        
        // 15 = 3 × 5
        testCase(factorizer, 15, createList(3, 5));
        
        // 30 = 2 × 3 × 5
        testCase(factorizer, 30, createList(2, 3, 5));
        
        // 42 = 2 × 3 × 7
        testCase(factorizer, 42, createList(2, 3, 7));
        
        // 35 = 5 × 7
        testCase(factorizer, 35, createList(5, 7));
        
        System.out.println();
    }
    
    /**
     * Test powers of prime numbers
     */
    private static void testPowersOfPrimes() {
        System.out.println("Testing Powers of Primes:");
        
        Factorizer factorizer = new Factorizer();
        
        // 4 = 2 × 2
        testCase(factorizer, 4, createList(2, 2));
        
        // 8 = 2 × 2 × 2
        testCase(factorizer, 8, createList(2, 2, 2));
        
        // 9 = 3 × 3
        testCase(factorizer, 9, createList(3, 3));
        
        // 27 = 3 × 3 × 3
        testCase(factorizer, 27, createList(3, 3, 3));
        
        // 25 = 5 × 5
        testCase(factorizer, 25, createList(5, 5));
        
        // 49 = 7 × 7
        testCase(factorizer, 49, createList(7, 7));
        
        System.out.println();
    }
    
    /**
     * Test larger numbers
     */
    private static void testLargerNumbers() {
        System.out.println("Testing Larger Numbers:");
        
        Factorizer factorizer = new Factorizer();
        
        // 100 = 2 × 2 × 5 × 5
        testCase(factorizer, 100, createList(2, 2, 5, 5));
        
        // 144 = 2 × 2 × 2 × 2 × 3 × 3
        testCase(factorizer, 144, createList(2, 2, 2, 2, 3, 3));
        
        // 1000 = 2 × 2 × 2 × 5 × 5 × 5
        testCase(factorizer, 1000, createList(2, 2, 2, 5, 5, 5));
        
        // 360 = 2 × 2 × 2 × 3 × 3 × 5
        testCase(factorizer, 360, createList(2, 2, 2, 3, 3, 5));
        
        // Large prime
        testCase(factorizer, 997, createList(997));
        
        System.out.println();
    }
    
    /**
     * Test examples from the problem statement
     */
    private static void testProblemExamples() {
        System.out.println("Testing Problem Statement Examples:");
        
        Factorizer factorizer = new Factorizer();
        
        // 100 = 2 × 2 × 5 × 5
        testCase(factorizer, 100, createList(2, 2, 5, 5));
        
        // 35 = 5 × 7
        testCase(factorizer, 35, createList(5, 7));
        
        // 24 = 2 × 2 × 2 × 3
        testCase(factorizer, 24, createList(2, 2, 2, 3));
        
        // 17 = 17
        testCase(factorizer, 17, createList(17));
        
        System.out.println();
    }
    
    /**
     * Helper method to test a single case
     */
    private static void testCase(Factorizer factorizer, int number, ArrayList<Integer> expected) {
        ArrayList<Integer> result = factorizer.primeFactors(number);
        
        if (result.equals(expected)) {
            System.out.println("  ✓ PASS: primeFactors(" + number + ") = " + result);
            testsPassed++;
        } else {
            System.out.println("  ✗ FAIL: primeFactors(" + number + ")");
            System.out.println("    Expected: " + expected);
            System.out.println("    Got:      " + result);
            testsFailed++;
        }
    }
    
    /**
     * Helper method to create an ArrayList from integers
     */
    private static ArrayList<Integer> createList(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }
}
