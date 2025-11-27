package DSA;

import java.util.Scanner;
//given the number n, count the number of digits in n.  
public class countDigits {
      public static void main(String[] args){
        System.out.println("Enter a number: ");
        int n = new Scanner(System.in).nextInt();

        int count = 0;
        int reversed = 0;
        while(n>0){
            int lastDigit = n%10;
            reversed = reversed*10 + lastDigit;
            n = n/10;
            count++;
        }
        System.out.println("The number of digits is: " + count);
        System.out.println("The reversed number is: " + reversed);
      }
}
