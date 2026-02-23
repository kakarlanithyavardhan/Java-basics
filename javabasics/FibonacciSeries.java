package javabasics;
import java.util.*;
public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int firstnum = 0;
        int secondnum = 1;

        for(int i = 1;i<=n;i++){
            System.out.println(firstnum + ",");
            int nextnum = firstnum+secondnum;
            firstnum = secondnum;
            secondnum = nextnum;

        }

    }
    
}
