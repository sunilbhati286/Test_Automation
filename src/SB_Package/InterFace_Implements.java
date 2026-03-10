package SB_Package;

import javax.xml.transform.Source;
import java.sql.SQLOutput;

public class InterFace_Implements implements Library_Booking{

    @Override
    public void bookISBN()
    {
        System.out.println("Book ISB is ABC001");
    }

    @Override
    public void bookAuthor()
    {
        System.out.println("Book ISB is Shiv Khera");
    }

    @Override
    public void bookSiz()
    {
        System.out.println("Book Size is 10 GM");
    }

    public static void main(String[] args)
    {
        InterFace_Implements itfimp = new InterFace_Implements();
        itfimp.bookAuthor();
        itfimp.bookSiz();
        itfimp.bookISBN();
    }
}
