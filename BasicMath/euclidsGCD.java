package BasicMath;

import java.util.Scanner;
public class euclidsGCD {
    public int GCD(int a, int b){
        while(a>0 && b>0){
            if(a>b)
                a = a%b;
            else 
                b = b % a;
        }
        if(a ==0){
            return b;
        }else
            return a;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter values:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        euclidsGCD obj = new euclidsGCD();

        int result = obj.GCD(a,b);
        System.out.println(result);
    }
}
