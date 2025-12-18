package hcltrainingday4;

import java.util.Scanner;

public class StringLength {
    public static int stringLength(String str){
        return str.length();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str=sc.nextLine();
        System.out.println("Length of the string: "+stringLength(str));
    }
}
