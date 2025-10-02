package com.java.zoho.round2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IntegerBreaker {
    public static void main(String[] args) {
        int n=10;
        List<Integer> lst=new ArrayList<>();
        Map<Integer,Integer> map=new HashMap<>();
        System.out.println(fun(n,0,lst,n,map));
    }
    public static int fun(int n,int max,List<Integer> lst,int original,Map<Integer,Integer> map){
        if(n<0) return 0;
        if(n==0){
            int prod=1;
            for(int i=0;i<lst.size();++i){
                prod*=lst.get(i);
            }
            return prod;
        }
        if(map.containsKey(n)) return map.get(n);
        for(int i=1;i<original;++i){
            lst.add(i);
            max=Math.max(max,fun(n-i,max,lst,original,map));
            lst.remove(lst.size()-1);
        }
        map.put(n,max);

        return max;
    }
}
