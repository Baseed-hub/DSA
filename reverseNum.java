package DSA;

import java.util.Scanner;

public class reverseNum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter num:");
        int n = sc.nextInt();
        int reversed = 0;
        while(n>0){
            int lastDigit = n %10;
            reversed = (reversed*10)+ lastDigit;
            n= n/10;
        }
        System.out.println("num:"+reversed);
    }
}