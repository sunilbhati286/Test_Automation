import java.util.Scanner;

public class ScannerClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Taking integer input
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        // Taking integer input
        System.out.print("Enter an String: ");
        String name = scanner.next();
        System.out.print("Enter a decimal number: ");
        double decimal = scanner.nextDouble();
        System.out.println("The value of Integer " +number);
        System.out.println("The value of String " +name);
        System.out.println("The value of String " +decimal);
    }
}
