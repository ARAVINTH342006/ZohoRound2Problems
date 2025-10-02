package com.java.practice;
import java.lang.reflect.Array;
import java.util.*;
public class MergeInterval {
    public static void main(String[] args) {
        int[][] arr={{1,4},{0,2},{3,5}};
        Arrays.sort(arr, (a, b) -> {
            if (a[0] != b[0])
                return Integer.compare(a[0], b[0]);  // First by start
            else
                return Integer.compare(a[1], b[1]);  // Then by end if start is same
        });
        List<List<Integer>> lst=new ArrayList<>();

        for(int[] i:arr){
            List<Integer> l=new ArrayList<>();
            for(int j:i){
                l.add(j);
            }
            lst.add(l);
        }
        System.out.println(lst);
        List<List<Integer>> result=new ArrayList<>();
        result.add(lst.getFirst());
        System.out.println(lst.getFirst());
        int curr=0;
        for (int i = 1; i < arr.length; i++) {
            if(result.get(curr).get(1)>=lst.get(i).get(0)){
                result.get(curr).set(1,Math.max(result.get(curr).get(1),lst.get(i).get(1)));
            }
            else{
                result.add(lst.get(i));
                ++curr;
            }
        }
        System.out.println(result);
    }
}
