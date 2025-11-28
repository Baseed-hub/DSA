package BasicMath;

import java.util.Scanner;
public class GCDcheck {
    public int GCD(int n1 , int n2){
        int gcd =0;
        for(int i= Math.min(n1,n2);i>=1;i--){
            if(n1%i ==0 && n2%i==0){
                gcd =i;
                break;
            }
        } 
        return gcd;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Value:");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        GCDcheck obj = new GCDcheck();

        int result = obj.GCD(n1,n2);
        System.out.println(result);
    }
}
