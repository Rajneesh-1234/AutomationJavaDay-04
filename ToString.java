package hcltrainingday4;

import java.util.Scanner;

public class ToString {
    public static String toStringMethod(String str){
        return str.toString();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str=sc.nextLine();
        System.out.println("Result of the string: "+toStringMethod(str));
    }

}
