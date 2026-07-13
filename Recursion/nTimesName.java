package Recursion;

import java.util.Scanner;

public class nTimesName {
    void printName(int i, int n){
        if(i>n){
            return;
        }
        System.out.println("Satyarth");
        printName(i+1, n);
    }
    public static void main(String args[]){
        int n = 3;
        int i = 1;
        nTimesName ob = new nTimesName();
        ob.printName(i,n);
    }
}
