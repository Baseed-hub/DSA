package Math;
import java.util.*;
public class printdivisors {
    public static void main(String[] args) {
        int n = 36;
        List<Integer> li = new ArrayList<>();
        for(int i =1; i*i<=n; i++){
            if(n%i ==0){
                li.add(i);
            }
            if( i != n/i){
                li.add(n/i);
            }
        }
        Collections.sort(li);
        System.out.println(li);

    }
    
}
