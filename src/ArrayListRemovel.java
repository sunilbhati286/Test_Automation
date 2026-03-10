import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListRemovel {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(50);
        marks.add(60);
        marks.add(70);
        marks.add(80);
        marks.add(90);
        marks.add(100);
        marks.add(30);
        marks.add(20);
        System.out.println("The list or marks before Remove : - " +marks);
        Iterator<Integer> itr = marks.iterator();
        while (itr.hasNext())
        {
            int num = itr.next();
            if (num==100)
            {
                itr.remove();
            }

        }
        System.out.println("The list or marks before Remove : - " +marks);
    }
}
