package Math;

public class amstrong {
    public static void main(String[] args) {
        int n =371;
        int temp = n;
        int sum = 0;
        while (temp>0){
            int ld = temp% 10;
            sum = sum + (ld*ld*ld);
            temp = temp/10;
            }if(sum == n){
                System.out.println("is amsttrong");
            }else
                System.out.println("not amstrong ");
        }           
    }

