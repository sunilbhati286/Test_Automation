import java.sql.SQLOutput;

public class ConstNew extends ConsructorParent{

    String name;
    int age;

   ConstNew(String name, int age) {
       //this.name = name;
      // this.age = age;
       System.out.println("This is Parameter Constructor");
       System.out.println(name);
       System.out.println(age);
    }

    public ConstNew()
    {
        System.out.println("This is Default Constructor");
    }

    public static void main(String[] args) {

        System.out.println("Hello New");
        ConstNew CON = new ConstNew();
        ConstNew CON1 = new ConstNew("Sunil", 50);




    }
}
