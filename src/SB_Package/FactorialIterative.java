package SB_Package;

public class FactorialIterative {
    public static void main(String[] args) {
        int n = 5;  // number for factorial
        int fact = 1;

        // Loop to calculate factorial
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial of " + n + " is: " + fact);
    }
}
