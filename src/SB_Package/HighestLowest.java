package SB_Package;

public class HighestLowest {
    public static void main(String[] args) {
        int [] arr = {4,5,10,15,25,30};

        int smallest = arr[0];
        int highest = arr[0];

        for (int i = 1; i < arr.length; i++)
        {
            if (arr[i]> highest)
            {
                highest = arr[i];
            }

            if (arr[i] < smallest)
            {
                smallest = arr[i];
            }
        }
        System.out.println("Smallest number = " + smallest);
        System.out.println("Largest number = " + highest);

    }

}
