package javabasics;

import java.util.Scanner;

public class  ReverseOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();
        System.out.println("Numbers from " + num + " down to 1:");
        for(int i = num;i>=1;i--){
            System.out.print(i +" ");

        }
        System.out.println("");


    }
    
}
