package hcltrainingday4;

import java.util.Scanner;

public class SubstringMethod {
    public static String substringMethod(String s,int index){
        return s.substring(index);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s=sc.nextLine();
        System.out.println("Enter a index: ");
        int index=sc.nextInt();
        System.out.println("Find the substring of the String: "+substringMethod(s,index));
    }

}
