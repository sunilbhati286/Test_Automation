public class StringBuilder1 {
    public static void main(String[] args) {

        String str = "World";
         str = str + " Hello";
        System.out.println(str);
        // Default Constructor (Empty StringBuilder)
        StringBuilder sb1 = new StringBuilder();

// Initializing with a string
        StringBuilder sb2 = new StringBuilder("Hello");
        System.out.println(sb2.append(" Pali"));
        System.out.println(sb2.reverse());
        System.out.println(sb2.length());
//
    }
}
