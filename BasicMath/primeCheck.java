package BasicMath;
import java.util.Scanner;

public class primeCheck {
    public boolean primeVal(int n){
        if(n<=1)
            return false;
        int count =0;
            for(int i=1;i*i<=n;i++){
                if(n %i == 0){
                    count++;
                    if((n/i) != i){
                       count++;
                    }
                }
            }
        return count ==2;
    }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("ENter num:");
            int n = sc.nextInt();

            primeCheck obj = new primeCheck();

            boolean result = obj.primeVal(n);

            System.out.println(result);
    }
}
