public class AbstractClass  implements InterfaceAnimal, InterfaceNature{
    public static void main(String[] args) {
        AbstractClass abt = new AbstractClass();
        abt.sleep();
        abt.Walk();
        abt.eat();
        abt.dance();

    }
    @Override
    public void sleep()
    {
        System.out.println("I can sleep");
    }

    @Override
    public void Walk()
    {
        System.out.println("I can Walk");
    }

    @Override
    public void eat()
    {
        System.out.println("I can eat");
    }

    @Override
    public void dance()
    {
        System.out.println("I can dance");
    }

//    abstract static void run()
//    {
//        System.out.println("I can run");
//    }
}
