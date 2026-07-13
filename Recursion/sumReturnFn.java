package Recursion;

public class sumReturnFn{
    public int fn(int n){
        if(n==0)
            return 0;

         return n+ fn(n-1);
    }
    public static void main(String[] args) {
        int n =5; 
        sumReturnFn obj = new sumReturnFn();
        int sum = obj.fn(n);
        System.out.println(sum);
    }
   
}
