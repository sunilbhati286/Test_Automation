package SB_Package;

public class ReverseTringle {
    public static void main(String[] args) {
       // int count = 6;
        int count = 6; // Number of rows

        for (int i = count; i >= 1; i--) { // Outer loop starts from count and decreases
            for (int j = 1; j <= i; j++) { // Inner loop prints stars
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }
    }
}
