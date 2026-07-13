package RevisionPatterns;

public class recursions {
    public static void main(String[] args) {
        int n =5;
        // recursions obj = new recursions();
        // obj.printName(n);

        // recursions obj2 = new recursions();
        // obj2.print1ToN(1,n);

        // recursions obj3 = new recursions();
        // obj3.printNto1(n);
        recursions.sumOfn(1, n);
    }   
    public void printName(int n){
        if(n>0){
            System.out.println("pluto");
            printName(n-1);
        }
    }
    public static void  print1ToN(int count,int n){
        if(count<= n){
            System.out.println(count);
            print1ToN(count+1,n);
        }
    }
    public static void printNto1(int n){
        if(n>0){
            System.out.println(n);
            printNto1(n-1);
        }
    }     
    public static int sumOfn(int i,int n,int sum){
        if(i>n){
            return sum;
        sum += i;
        sumOfn(i+1, n);
        }
    }
}


