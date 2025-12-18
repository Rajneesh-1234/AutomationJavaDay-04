package hcltrainingday4;

import java.util.Scanner;

public class TrimMethod {
    public static String trimMethod(String s){
        return s.trim();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String s1 and s2: ");
        String s=sc.nextLine();
        System.out.println("Trim of the Stirng : "+trimMethod(s));
    }

}
