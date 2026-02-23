package javabasics;

public class LcmOfTwoNumbers {
    public static int findGCD(int a, int b) {
        while (b !=0){
            int temp = b;
            b = a % b;
            a = temp;

        }
        return a;
        
    }
    public static int findLCM(int a,int b) {
        return(a * b) / findGCD(a , b);
    }
    public static void main(String[] args) {
        int a = 12;
        int b = 10;
        System.out.println("LCM of" + a + "and" + b + "is :" + findLCM(a,b));
    }
    
}
