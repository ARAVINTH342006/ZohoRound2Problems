package com.java.backtracking;

import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SwapingPermutation {
    public static void main(String[] args) {
//        int[] arr={1,2,3};
//        List<int[]> lst=new ArrayList<>();
//        fun(0,arr,lst);
//
//        for(int[] a:lst) {
//            System.out.println(Arrays.toString(a));
//        }
        System.out.println("hello".indexOf("el"));
    }
    public static void fun(int index,int[] arr,List<int[]> lst){
        if(index==arr.length){
            int[] a=new int[arr.length];
            for(int j=0;j< arr.length;++j) a[j]=arr[j];
            lst.add(a);
            return;
        }
        for(int i=index;i<arr.length;++i){
            swap(i,index,arr);
            fun(index+1,arr,lst);
            swap(i,index,arr);
        }
    }

    public static void swap(int i,int j,int[] arr){
        arr[i]=arr[i]+arr[j]-(arr[j]=arr[i]);
    }
}
