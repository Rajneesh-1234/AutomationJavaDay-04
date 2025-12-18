package hcltrainingday4;

import java.util.Scanner;

public class IndexOfMethod {
    public static int indexOfMethod(String s1,String search){
        return s1.indexOf(search);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String s1 and s2: ");
        String s1=sc.nextLine();
        String search=sc.nextLine();
        System.out.println("this string are available and find index positon at index: "+indexOfMethod(s1,search));
    }

}
