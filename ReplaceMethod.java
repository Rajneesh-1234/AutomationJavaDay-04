package hcltrainingday4;

import java.util.Scanner;

public class ReplaceMethod {
    public static String replaceMethod(String s,String replace){
        return s.replace(s,replace);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String s1 and s2: ");
        String s=sc.nextLine();
        String replace=sc.nextLine();
        System.out.println("After replace of the Stirng : "+replaceMethod(s,replace));
    }

}
