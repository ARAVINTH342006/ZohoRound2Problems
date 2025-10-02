package com.java;

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        String str=  "babad";
        int max=1;
        int store1=0;
        int store2=str.length();
        for(int i=1;i<str.length()-1;++i){
            int l;
            int r;
            if(str.length()%2==0){
                l=i-1;
                r=i;
            }
            else{
                l=i;
                r=i;
            }
            while(l>=0 && r<str.length()){
                if(str.charAt(l)==str.charAt(r)){
                    store1=l;
                    store2=r;
                }
                else{
                    break;
                }
                l--;
                r++;
            }
        }
        System.out.println(str.substring(store1,store2+1));
    }
}
