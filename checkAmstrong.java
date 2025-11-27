package DSA;

import java.util.Scanner;
public class checkAmstrong {
    public static boolean amstrong(int n){
        int temp = n;
        int sum =0;
        while(temp!=0){
             int lastDigit = temp%10;
             sum  = sum+(lastDigit*lastDigit*lastDigit);
             temp = temp/10;
        }
        return n ==sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter num:");
        int n = sc.nextInt();

        boolean result =amstrong(n);
        if(result){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}
