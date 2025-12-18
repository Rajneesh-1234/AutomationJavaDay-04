package hcltrainingday4;

import java.util.Scanner;

public class ToLowerCaseMethod {
    public static String toLowerCaseMethod(String s){
        return s.toLowerCase();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String s1 and s2: ");
        String s=sc.nextLine();
        System.out.println("Lowercase of the Stirng : "+toLowerCaseMethod(s));
    }

}
