package com.java.zoho.round2;

public class Bitwise {
    public static void main(String[] args) {
        int a=2;
        int b=6;
        int c=8;

        int count=0;
        while(a!=0 || b!=0 || c!=0){
            if(((a&1) | (b&1)) != (c&1)){
                if(((a&1)==1 && (b&1)==1) && (c&1)==0){
                    count+=2;
                }
                else{
                    count++;
                }
            }
            a>>=1;
            b>>=1;
            c>>=1;
        }
        System.out.println(count);
    }
}
