package javabasics;
import java.util.*;
public class Largest_of_two_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        System.out.println("enter the number");

        int num2 = sc.nextInt();
        System.out.println("enter the number");

        if(num1 > num2){
            System.out.println("largest number is num1 :" );
        }
        else if(num2 > num1){
            System.out.println("laggest number is num2 :");
        }
        sc.close();
        
    }
    
}
