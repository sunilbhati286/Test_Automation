public class StringPrg {
    public static void main(String[] args) {
        String str = "Sunil";
        String str1 = "Sunil";
        String str2 = "Sunil";
        String str3 = new String("Sunil");
        String str4 = new String("Sunil");

        System.out.println(str4==str3);
        System.out.println(str3.equals("sunil"));
        System.out.println(str3.charAt(0));
        System.out.println(str.concat(" Bhati"));
        System.out.println(str.equals("Anil"));
        System.out.println(str.compareTo("str4"));
        System.out.println(str.compareToIgnoreCase("Sunil"));
    }
}
