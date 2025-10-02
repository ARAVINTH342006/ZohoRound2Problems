package com.java.practice;

import java.util.Scanner;

public class RecursionPractice {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        //printNNumbers(n,1);
        //decimal_to_binary(n);
        char[] arr={'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F','G','H'};
        decimal_to_hexadecimal(n,arr);
    }
    public static void printNNumbers(int n,int i){
        if(i==n+1) return;
        System.out.print(i+" ");
        printNNumbers(n,i+1);
    }
    public static void decimal_to_binary(int n){
        if(n==0) return;
        decimal_to_binary(n/2);
        System.out.print(n%2+" ");
    }
    public static void decimal_to_hexadecimal(int n,char[] arr){
        if(n==0) return;
        decimal_to_hexadecimal(n/16,arr);
        System.out.print(arr[n%16]+" ");
    }

}
