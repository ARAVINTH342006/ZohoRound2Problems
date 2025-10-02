
package com.java.practice;

import java.util.ArrayList;
import java.util.List;

public class Permutation {
    public static void main(String[] args) {
        int[] arr={1,2,3};
        List<Integer> lst1=new ArrayList<>();
        List<List<Integer>> lst2=new ArrayList<>();
        permutation(0,arr,lst1,lst2);
        System.out.println(lst2);
    }
    public static void permutation(int i,int[] arr,List<Integer> lst1,List<List<Integer>> lst2){
        if(i>=arr.length){
           
                lst2.add(new ArrayList<>(lst1));

            return;
        }
        lst1.add(arr[i]);
        permutation(i+1,arr,lst1,lst2);
        lst1.remove(lst1.size()-1);
        permutation(i+1,arr,lst1,lst2);
    }
}
