package Recursion;

public class backtracking1ToN {
    public void printN(int i, int n){
        if(i>n)
            return;
        printN(i+1, n);
        System.out.println(i);
    }
    public static void main(String[] args) {
        int i=1;
        int n=5;
        backtracking1ToN obj = new backtracking1ToN();
        obj.printN(i, n);
    }
}
