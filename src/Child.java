public class Child extends Parent{
   @Override
   public  void  Sleep()
   {
             super.Sleep();
              System.out.println("Child can also sleep ");
    }

    public static void main(String[] args)
    {
        Child cld = new Child();
        cld.Walk();
        //cld.Sleep();
        cld.Sleep();
        cld.Talk();

    }
}
