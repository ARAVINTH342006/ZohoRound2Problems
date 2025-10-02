package com.java.practice;
import java.awt.image.AreaAveragingScaleFilter;
import java.util.*;

public class ResursionProblem {
    public static void main(String[] args) {
        List<Integer> lst=new ArrayList<>();
        lst.add(3);
        lst.add(1);
        lst.add(2);
        int n=lst.size();
        List<Integer> l=new ArrayList<>();
        List<List<Integer>> lst1=new ArrayList<>();
        subsequence(0,n,lst,lst1,l);
        System.out.println(lst1);
    }
    public static void subsequence(int i,int n,List<Integer> lst,List<List<Integer>> lst1,List<Integer> l){
        if(i>=n){
            lst1.add(new ArrayList<>(l));
            return;
        }
        l.add(lst.get(i));
        subsequence(i+1,n,lst,lst1,l);
        l.remove(l.size()-1);
        subsequence(i+1,n,lst,lst1,l);
    }
}
