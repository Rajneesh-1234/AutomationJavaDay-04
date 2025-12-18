package hcltrainingday4;

import java.util.Scanner;

public class EmptyMethod {
    public static boolean isEmpty(String str){
        return str.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str=sc.nextLine();
        System.out.println("Is "+ str+ " empty? : "+isEmpty(str));
    }

}
