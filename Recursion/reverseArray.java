package Recursion;

public class reverseArray {
    public void f(int i, int ar[], int n){
        if(i>=n/2){
                return;
        }
        int temp = ar[i];
        ar[i] = ar[n-i-1];
        ar[n-i-1] = temp;
        f(i+1,ar,n);
    }
    public static void main(String args[]){
        int n = 5;

        int ar[] = new int[n];
        for(int i=0;i<n;i++){
            ar[i] = i+1;
        }
        reverseArray obj = new reverseArray();
        for(int i=0;i<n;i++){
            obj.f(0,ar,n);
        }
        for(int i=0;i<n;i++){
            System.out.print(ar[i]+ " ");
        }
    }
}
