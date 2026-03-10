import java.sql.SQLOutput;

public class RevString {
    public static void main(String[] args) {
        String str = "Sunil Bhati";
        String Reverse = "";
        System.out.println("The value of String is  " +str);
       for (int i = str.length() - 1; i >= 0; i--)
        {
            Reverse += str.charAt(i);
        }
        System.out.println("The Reverse String is  " +Reverse);
    }
}
