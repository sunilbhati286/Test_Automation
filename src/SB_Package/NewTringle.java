package SB_Package;

public class NewTringle {
    public static void main(String[] args) {
        int count = 5;
        for (int i = 1; i <= count; i++) { // Outer loop controls rows
            for (int j = 1; j <= i; j++) { // Inner loop controls stars
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }
    }
}
