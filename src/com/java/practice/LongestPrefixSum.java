package com.java.practice;

import java.util.Scanner;

public class LongestPrefixSum {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int k=scan.nextInt();

        while(n!=0){
            if(n%k==0){
                System.out.println(n);
                return;
            }
            n=n/10;
        }
        System.out.println(-1);
    }
}
