package DSA;

import java.util.Scanner;

public class factorsBrute {
    public void factors(int n){
        for(int i=1;i<=n;i++){
            if(n%i ==0){
                System.out.print(i+ " ");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value");
        int n = sc.nextInt();
        
        factorsBrute obj = new factorsBrute();
        obj.factors(n);
        

    }
    
}
