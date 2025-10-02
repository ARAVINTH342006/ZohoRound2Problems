package com.java.practice;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        //String str=scan.nextLine();
        //System.out.println(ispalindrome2(str));
        String[] st={"abc","ab","ab","cdd","eye"};
        isPalindrome3(st);
    }
    public static boolean isPalindrome(String str){
        for(int i=0;i<str.length()/2;++i){
            if(str.charAt(i)!=str.charAt(str.length()-1-i)){
               return false;
            }
        }
        return true;
    }
    public static boolean ispalindrome2(String str){
        int xor=0;
        for(char c:str.toCharArray()){
            xor=xor^(1<<(c-'a'));
        }
        return (xor==0 || (xor & xor-1)==0);
    }

    public static void isPalindrome3(String[] str){
        int result=0;

        for(int i=0;i<(1<<str.length) ; ++i){
            StringBuilder s=new StringBuilder();
            int count=0;
            for(int j=0;j<str.length;++j){
                if((i & (1<<j)) !=0 ) {
                    s.append(str[j]);
                    ++count;
                }
            }
            if(count>=2){
                System.out.println(s.toString()+" "+count);
                if(ispalindrome2((s.toString()))){
                    ++result;
                    System.out.println(s.toString());
                }
            }
        }
        System.out.println(result);
    }
}
