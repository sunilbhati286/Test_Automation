import java.util.Iterator;
import java.util.LinkedHashSet;

public class HashSet {

    public static void main(String[] args) {
        LinkedHashSet set = new LinkedHashSet();
        set.add("Sunil Bhati");
        set.add("Pali Bhati");
        set.add("sunil Bhati");
        set.add("Manoj Bhati");
        set.add("Sharad Bhati");
        set.add("Paras Bhati");
//        System.out.println(set);
        Iterator itr = set.iterator();
       while ( itr.hasNext())
       {
           Object obj = itr.next();
           System.out.println(obj);
        }

    }
}
