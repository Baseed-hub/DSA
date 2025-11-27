package DSA;
import java.util.*;
import java.io.*;

public class anagram {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("String 1:");
        String a = sc.nextLine().toLowerCase();

        System.out.println("String 2:");
        String b = sc.nextLine().toLowerCase();

        if(a.length() != b.length()){
            System.out.println("false");
            return;
        }

        boolean isAnagram = true;

        for(int i=0;i<a.length();i++){
            char c = a.charAt(i);
            int count1=0, count2=0;

            for(int j=0;j<a.length();j++){
                if(a.charAt(j) == c){
                    count1++;
                }
            }

            for(int j=0;j<b.length();j++){
                if(b.charAt(j) == c){
                    count2++;
                }
            }
            if(count1 != count2){
                isAnagram =false;
                break;
            }   
        }
        if(isAnagram){
            System.out.println("nigga");
        }else{
            System.out.println("fcuk");
        }
        sc.close();   
    }     
    
}
