package javabasics;

public class gcd {
    public static int findgcd(int a,int b){
        while (b !=0){
            int temp = b;
            b = a % b;
            a = temp;

        }
        return a;
    }
    public static void main(String[] args) {
        int a = 36;
        int b = 60;
        System.out.println("gcd of" + a + "and" + b + "is :" +findgcd(a,b));
    }
    
   
}
