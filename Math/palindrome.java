package Math;
import java.util.*;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp=n;
        int rev =0;
        while(temp>0){
            int p = temp%10;
            rev = rev*10+p;
            temp = temp/10;
        }
        if(rev == n){
            System.out.println("fuck ye");
        }else
            System.out.println("hell na");
    }
}
