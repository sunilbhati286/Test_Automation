import java.lang.Exception;

public class ArrayExp {
    public static void main(String[] args) {
        int[] marks = {1,5,15};
        try {
            int a = 20;
            int b = 0;
            int c = a/b;
            System.out.println(c);
            System.out.println(marks[5]);
        } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
            System.out.println("The Exception's are " + e.getClass().getSimpleName() + " - " + e.getMessage());;
        }
    }
}
