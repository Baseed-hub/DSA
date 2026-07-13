package RevisionPatterns;

public class factorialRecursion {
    public static void main(String[] args) {
        int n =5;

        int result = factorialRecursion.factorial(n);
        System.out.println(result);
    }
    public static int factorial(int n){
        if(n==1 || n==0){
            return 1;
        }
        else{
            return n * factorial(n-1);
        }
    }
    public static int paraFact(int n, int i){
        if(n==0){
            return i;
        }else{
            i = i*n;
            return paraFact(n-1, i);
            }
    }
}
