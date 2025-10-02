package com.java.practice;

import java.util.*;

public class pascalTriangle {
    public static void main(String[] args) {
        List<List<Integer>> lst=new ArrayList<>();
        int N=5;
        if(N==1){
            lst.add(Arrays.asList(1));
        }
        if(N==2){
            lst.add(Arrays.asList(1));
            lst.add(Arrays.asList(1,1));
        }
        if(N>2){
            lst.add(Arrays.asList(1));
            lst.add(Arrays.asList(1,1));
        }
        for(int r=2;r<N;++r){
           List<Integer> l=new ArrayList<>();
           List<Integer> l1=lst.get(lst.size()-1);
           l.add(1);
           for(int c=0;c<l1.size()-1;c++){
               int first=l1.get(c);
               int second=l1.get(c+1);
               l.add(first+second);
           }
           l.add(1);
           lst.add(l);
        }
        System.out.println(lst);
    }
}
