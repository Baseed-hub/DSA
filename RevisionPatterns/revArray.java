package RevisionPatterns;
import java.util.*;

public class revArray {
    public static void main(String[] args) {
        int[] ar = {1,2,3,4,5};
        int[] newAr = swap(ar);
        for(int i=0;i<ar.length;i++){
            System.out.println(ar[i]);
        }
    }
    public static int[] swap(int[] ar){
        int n = ar.length;
        for(int i=0;i<n/2;i++){
                int temp = ar[i];
                ar[i]= ar[n-i-1];
                ar[n-i-1] = temp;
        }
        return ar;
    }
}
