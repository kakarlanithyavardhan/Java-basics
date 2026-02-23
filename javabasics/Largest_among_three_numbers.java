package javabasics;
import java.util.*;
public class Largest_among_three_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        System.out.println("enter the number");

        int b = sc.nextInt();
        System.out.println("enter the number");


        int c = sc.nextInt();
        System.out.println("enter the number ");


        if(a>b){
            System.out.println("largest number is a");
        }
        else if(b>c){
            System.out.println("largest number is b");
        }
        else if(c>a){
            System.out.println("largest number is c");

        }
    }
    
}
