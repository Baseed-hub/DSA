package Recursion;

public class checkPalindrome {

    public static boolean f(String s, int i){

        if(i >= s.length()/2){
            return true;
        }

        if(s.charAt(i) != s.charAt(s.length()-i-1)){
            return false;
        }

        return f(s, i+1);
    }

    public static void main(String[] args) {

        String s = "madam";

        boolean result = f(s, 0);

        System.out.println(result);
    }
}