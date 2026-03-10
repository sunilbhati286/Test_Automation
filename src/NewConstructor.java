public class NewConstructor extends ConsructorParent{

    int age;
    String name;
    String newclass;

    NewConstructor ()
    {
        System.out.println("Default Constructor is Called");
    }

    public NewConstructor(int newage, String newname) {
        this.age = newage;
        this.name = newname;
        System.out.println("Parameterized Constructor: Age = " + age + ", Name = " + name);
    }

      public NewConstructor(int i, String new_ame, String new_class)
      {

          this.age = i;
          this.name = new_ame;
          this.newclass = new_class;

    }


    public static void main(String[] args) {

        NewConstructor ncr = new NewConstructor();
        NewConstructor ncr3 = new NewConstructor();
        NewConstructor ncr4 = new NewConstructor();
        NewConstructor ncr1 = new NewConstructor(20,"Sunil");
        NewConstructor ncr2 = new NewConstructor(25,"Hinal");
        NewConstructor ncr5 = new NewConstructor(12,"Diya" ,"6 Class");
       // System.out.println(age);


    }
}
