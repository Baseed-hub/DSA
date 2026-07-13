package Recursion;

public class factorialR{
    public int fn(int n){
        if(n==0)
            return 1;

         return n*fn(n-1);
    }
    public static void main(String[] args) {
        int n =4; 
        factorialR obj = new factorialR();
        int val = obj.fn(n);
        System.out.println(val);
    }
   
}
