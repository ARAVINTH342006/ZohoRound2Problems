package com.java;

public class MultipleString {
    public static void main(String[] args) {
        String num1="123";
        String num2="456";
        int rem=0;
        StringBuilder sb=new StringBuilder();
        int i=num1.length()-1;
        int j=num2.length()-1;
        while(i>=0 && j>=0){
            int val=(num1.charAt(i)-'0')*(num2.charAt(j)-'0')+rem;
            sb.append(val%10);
            rem=val/10;
            i--;
            j--;
        }
        while(i>=0){
            int val=(num1.charAt(i)-'0')+rem;
            sb.append(val%10);
            i--;
        }
        while(j>=0){
            int val=(num2.charAt(j)-'0')+rem;
            sb.append(val%10);
            j--;
        }
        if(rem!=0) sb.append(rem);
        System.out.println(sb.reverse().toString());
    }
}
