package com.java.practice;

import java.util.Scanner;

public class Hcf {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
//        long n1= scan.nextLong();
//        long n2= scan.nextLong();
        int[] arr={90,60,45,18,900};
        if(arr.length==1){
            System.out.println(1);
            return;
        }
        int gcd=arr[0];
        for(int i=1;i<arr.length;++i){
            gcd=hcf(gcd,arr[i]);
        }
        System.out.println(gcd);
    }
    public static int hcf(int n1,int n2){
//        long store=1;
//        for(long i=2;i<Math.min(n1,n2);++i){
//            if(n1%i==0 && n2%i==0){
//                store=i;
//            }
//        }
//        return store;
        return n2==0 ? n1 :hcf(n2,n1%n2);
    }
}
