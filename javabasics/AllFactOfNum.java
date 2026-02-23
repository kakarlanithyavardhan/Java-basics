package javabasics;

import java.util.Scanner;

public class AllFactOfNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();

        System.out.println("Factors of" + num + ":");
        for(int i = 0;i<=num;i++){
            if(num % i == 0){
                System.out.print(i + " ");
            }
        }
        sc.close();
    }

    
}
