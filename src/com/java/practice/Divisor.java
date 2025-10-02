package com.java.practice;

public class Divisor {
    public static void main(String[] args) {
        System.out.println(-2147483648-1);
        System.out.println(fun(Math.abs(-2147483648),Math.abs(-1),0));
    }
    public static int fun(int divident,int divisor,int count){
        if(divident<divisor) return count;
        return fun(divident-divisor,divisor,count+1);
    }
}
