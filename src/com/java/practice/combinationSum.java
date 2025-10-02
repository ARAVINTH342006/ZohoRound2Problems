package com.java.practice;
import java.util.*;

public class combinationSum {
    public static void main(String[] args) {
        int[] arr={2,5,2,1,2};
        Arrays.sort(arr);
        List<List<Integer>> l=combinationsum(arr,5);
        System.out.println(l);
    }
    public static List<List<Integer>> combinationsum(int[] candidates, int target) {
        Set<List<Integer>> rs=new HashSet<>();
        List<Integer> lst=new ArrayList<>();
        int len=candidates.length;
        fun(0,len,candidates,target,lst,rs);
        return new ArrayList<>(rs);
    }
    public static void fun(int i,int len,int[] candidates,int target,List<Integer> lst,Set<List<Integer>> rs){
        // if(target==0){
        //     rs.add(new ArrayList<>(lst));
        //     return;
        // }
        if(len==i){
            if(target==0){
                rs.add(new ArrayList<>(lst));
            }
            return;
        }
        if(candidates[i]<=target){
            lst.add(candidates[i]);
            fun(i+1,len,candidates,target-candidates[i],lst,rs);
            lst.remove(lst.size()-1);
        }
        fun(i+1,len,candidates,target,lst,rs);
    }
}
