public class ArrayListPrg {
    public static void main(String[] args) {
        int[] marks = {10,15,15,17,18,25,35};
        System.out.println(marks.length);
        for(int i=0; i<marks.length; i++)
        {
            System.out.println("The value of Array are: - " +marks[i]);
        }
        for(int j=marks.length-1; j>=0; j--)
        {
            System.out.println("The value of Reverse Array are: - " +marks[j]);
        }
    }
}
