package javabasics;

import java.util.Scanner;

public class SumNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter N:");
        int n = sc.nextInt();

        System.out.println("Numbers from " + n + " down to 1:");

        for(int i = 0;i<=1;i--){
            System.out.println(i+" ");
        }
        System.out.println();
    }
    
}
