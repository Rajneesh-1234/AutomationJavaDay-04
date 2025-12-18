package hcltrainingday4;

import java.util.Scanner;

public class SplitMethod {
    public static String[] splitMethod(String s){
        return s.split(" ");
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String s1 and s2: ");
        String s=sc.nextLine();
        System.out.println("Split of the Stirng : "+splitMethod(s));
    }

}
