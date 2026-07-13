package Math;
// this code is the efficient form for finding GCD using euclids algo 
public class euclidsGCD {
    public static void main(String[] args) {
        int n1 = 18;
        int n2 = 48;
        while(n1>0 && n2>0){
            if(n1>n2)
                n1 = n1%n2;
            else 
                n2 = n2%n1;
        }
        if(n1 == 0)
            System.out.println(n2);
        else 
            System.out.println(n1);
    }  
        
    
}
