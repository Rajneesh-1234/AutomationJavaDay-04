package hcltrainingday4;

import java.util.Scanner;

public class ContainsMethod {
    public static boolean containsMethod(String s1,String search){
        return s1.contains(search);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String s1 and s2: ");
        String s1=sc.nextLine();
        String search=sc.nextLine();
        System.out.println("this string are available ? : "+containsMethod(s1,search));
    }

}
