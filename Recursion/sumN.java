package Recursion;

public class sumN {
    public void sum(int i,int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }
        sum(i-1,sum+i);
    }
    public static void main(String[] args) {
        int n =5; 
        int sum =0;
        sumN obj = new sumN();
        obj.sum(n,sum); 
    }
}
