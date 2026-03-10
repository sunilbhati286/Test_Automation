package SB_Package;

public class LeftPyaramid {
    public static void main(String[] args) {
        int n = 5; // Number of rows

        for (int i = 1; i <= n; i++) { // Outer loop for rows
            for (int j = 1; j <= n - i; j++) { // Print spaces
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) { // Print stars
                System.out.print("*");
            }
            System.out.println(); // Move to next line
        }
    }
    }

