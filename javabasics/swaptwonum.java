package javabasics;

import java.util.Scanner;

public class swaptwonum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter first number");
        int a = sc.nextInt();

        System.out.println("enter second number");
        int b = sc.nextInt();

        System.out.println("before swap: a = " + a + ", b = " + b);

        a = a+b;
        b = a-b;
        a = a-b;

        System.out.println("after swap :a = " + a + ", b = " + b);
    }
    
}
