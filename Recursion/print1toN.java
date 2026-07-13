package Recursion;

public class print1toN {
    public void printN(int i, int n){
        if(i>n){
            return;
        }
        System.out.println(i);
        printN(i+1,n);
    }
    //inverse
    public void inversePrintN(int i, int n){
        if(i<1){
        return;
        }
        System.out.println(i);
        inversePrintN(i-1, n);
    }
    
    public static void main(String[] args) {
        int n=5;
        int i=1;
        print1toN obj = new print1toN();
        obj.inversePrintN(n, n);

    }
}


