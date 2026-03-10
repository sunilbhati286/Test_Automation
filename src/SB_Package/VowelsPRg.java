package SB_Package;

import java.util.Scanner;

public class VowelsPRg {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("Please enter any String: - ");
        String str = scr.nextLine();
        int vowels = 0;
        int constant = 0;
        System.out.println(str.toLowerCase());
        for(int i = 0; i< str.length(); i++)
        {
            char c = str.charAt(i);
            //System.out.println(c);
            if (c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
            {
                vowels++;
            }
            constant++;
        }
        System.out.println("Number of Vowels: " + vowels);
        System.out.println("Number of Consonants: " + constant);

    }
}
