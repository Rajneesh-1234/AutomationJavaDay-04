package hcltrainingday4;

import java.util.Scanner;

public class CompareToMethod {
    public static boolean compareToMethod(String s1,String s2){
        return s1.compareTo(s2)==0;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String s1 and s2: ");
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        System.out.println("Are String Equals? : "+compareToMethod(s1,s2));
    }

}
