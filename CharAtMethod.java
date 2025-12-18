package hcltrainingday4;

import java.util.Scanner;

public class CharAtMethod {
    public static char charAtMethod(String str, int index){
        return str.charAt(index);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str=sc.nextLine();
        int index=sc.nextInt();
        System.out.println("Find character of the string is: "+charAtMethod(str,index));
    }

}
