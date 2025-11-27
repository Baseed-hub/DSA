package DSA;

import java.util.ArrayList;
import java.util.Scanner;

public class factorsOpt {
    public void printDivison(int n){
        ArrayList<Integer> ls = new ArrayList<>();
        for(int i=1; i<=Math.sqrt(n); i++){
            if(n % i == 0){
                ls.add(i);
                if((n/i)!= i){
                    ls.add(n/i);
                }
            }
        }
        ls.sort(null);
            System.out.println(ls);
    }    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();

        factorsOpt obj = new factorsOpt();
        obj.printDivison(n);
    }
}
