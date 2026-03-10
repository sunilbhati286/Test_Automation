public class MAXMINArray {
    public static void main(String[] args) {
        int[] numbers = {1,5,15,25,35,78,90,80,105,120,0};
        int max = numbers[0];
        int min =numbers[0];
        for(int i = 1; i < numbers.length; i++)
        {
            if (numbers[i]>max)
            {
                max = numbers[i]; // Update max if current element is greater
            }
            if (numbers[i] < min) {
                min = numbers[i]; // Update min if current element is smaller
            }
        }
        System.out.println("Lowest Number: " + min);
        System.out.println("Highest Number: " + max);
    }
}
