package com.java.practice;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.*;


public class HashMapLesson {
    public static void main(String[] args) {
        Map<Character,Integer> map=new HashMap<>();
        String r="bb";
        String m="aab";

        for(char ch:m.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }


        TreeMap<Integer,String> tree=new TreeMap<>();

        tree.put(10,"arun");
        tree.put(1,"aravinth");
        tree.put(5,"karthik");
        for (char ch:r.toCharArray()){
            if(map.get(ch)<=0){
                System.out.println(false);
               // return;
            }
            else{
                map.computeIfPresent(ch,(a,b)->{
                    return b-1;
                });
            }
        }
        System.out.println(true);
        List<Integer> lst=new ArrayList<>();
        lst.add(4);
        lst.add(1);
        lst.add(5);
        Collections.sort(lst,Collections.reverseOrder());
        System.out.println(lst);
        int[] arr=new int[]{90,25,67};
        Arrays.sort(arr);
        System.out.println();
    }

}
