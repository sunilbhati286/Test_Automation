package SB_Package;

public class Class_Tringle {
    public static void main(String[] args) {
        int[] marks = {1,2,15,25,78,98};
        int count = 0;
        System.out.println("Size of Array is : - " +marks.length);
        for(int i = 0; i<marks.length; i++){

            System.out.println("The value of Array are: -" +marks[i]);
            count = count+marks[i];
            System.out.println("Value of Array are: - "+count);
        }
    }

}
