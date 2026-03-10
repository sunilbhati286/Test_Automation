public class Exception {
    public static void main(String[] args) {
        int a = 10;
        int b = 2;
        int c = 0;
        try
        {
            c = a/b;
        }
        catch (java.lang.Exception e)
        {
            System.out.println(e.getMessage());

        } finally
        {
            System.out.println("I am finally method i wll run everytime");
        }

        System.out.println("The value of C is " +c);
    }
}
