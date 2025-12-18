package hcltrainingday4;

import java.util.Scanner;

public class MatchesMethod {
    public static boolean matchesMethod(String s){
        return s.matches("[A-Za-z0-9]+");
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s=sc.nextLine();
        System.out.println("Is this string matches the pattern?: "+matchesMethod(s));
    }

}
