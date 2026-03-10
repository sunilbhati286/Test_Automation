import java.util.ArrayList;
import java.util.Iterator;

public class NewArrayList {
    public static void main(String[] args) {
        ArrayList ary = new ArrayList();
        ary.add("Sharad");
        ary.add(12);
        ary.add("Sunil Kumar");
        ary.add(25);
        ary.add("Manoj");
        ary.add(30);
        System.out.println(ary.size());
        System.out.println(ary.get(0).toString());
        System.out.println(ary.contains(12));
        System.out.println(ary);
//        for(Object o : ary) // for each loop for the Array list
//        {
//            System.out.println(o);
////        }
//        for(int i = 0; i<ary.size(); i++)
//        {
//            System.out.println(ary.get(i));
//
//        }
        Iterator itr = ary.iterator();
        while (itr.hasNext())
        {
           Object item = itr.next();
            System.out.println(item);

        }


    }
}
