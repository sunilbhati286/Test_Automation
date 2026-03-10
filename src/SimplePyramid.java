import java.sql.SQLOutput;
import java.util.Scanner;

public class SimplePyramid {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        //int numbers = scr.nextInt();
        //System.out.println(+numbers);
        System.out.print("Enter an Number: ");
        int number = scr.nextInt();
        for (int i = 1; i <= number; i++)
        {
            for (int j = 1; j <= i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
