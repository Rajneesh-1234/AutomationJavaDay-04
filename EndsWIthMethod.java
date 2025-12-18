package hcltrainingday4;

import java.util.Scanner;

public class EndsWIthMethod {
    public static int endsWithMethod(String s1,String search){
        return s1.lastIndexOf(search);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String s1 and s2: ");
        String s1=sc.nextLine();
        String search=sc.nextLine();
        System.out.println("Finds the ending index: "+endsWithMethod(s1,search));
    }

}
