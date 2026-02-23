package javabasics;
import java.util.Scanner;
public class SwapWithTem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter first number (a) :");
        int a = sc.nextInt();

        System.out.println("enter second number (b) :");
        int b = sc.nextInt();

        System.out.println("before swap : a = "+a+",b =" +b);
        int temp = a;
    a = b;
    b = temp;
    System.out.println("after swap");
    sc.close();

    }
   
    
}
