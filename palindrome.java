package DSA;

import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Num:");
        int n = sc.nextInt();
        int org = n;
        int reversed = 0;
        while(org>0){
            int lastDigit = org%10;
            reversed = (reversed*10)+lastDigit;
            org = org/10;
        }
        if(reversed == n){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}
