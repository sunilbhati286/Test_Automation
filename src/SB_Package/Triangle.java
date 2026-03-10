package SB_Package;

public class Triangle {
    public static void main(String[] args) {



        int a = 10;
        int b = 10;
        int c = 10;

        if (a == b && b==c)
        {
            System.out.println("Its a Equilateral Triangle\t");

        } else if (a==b && b!=c)
        {
            System.out.println("its Isosceles Triangle\t");
        } else if (a!=b && b!=c)
        {
            System.out.println("It's a Scalene Triangle");
        }
    }



}
