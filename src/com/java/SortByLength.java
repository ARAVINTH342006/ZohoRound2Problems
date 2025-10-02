package com.java;

import java.util.Arrays;

public class SortByLength {
    public static void main(String[] args) {
        String[] s={"hi","hello","h","a","aaa","aha","aba"};
        Arrays.sort(s,(a,b)->{
            return Character.compare(a.charAt(0),b.charAt(0));
        });
        //System.out.println(Arrays.toString(s));
        Arrays.sort(s,(a, b)-> {
            if(b.length()==a.length()){
                for(int i=0;i<a.length();++i){
                    if(a.charAt(i)==b.charAt(i)){
                        continue;
                    }
                    else{
                        return Character.compare(a.charAt(i),b.charAt(i));
                    }
                }
            }
            return Integer.compare(a.length(),b.length());
        });
        System.out.println(Arrays.toString(s));
        StringBuilder sb=new StringBuilder("bhibv");
        String str="hello";
        System.out.println(str.substring(2,4).compareTo("ll"));
    }
}
