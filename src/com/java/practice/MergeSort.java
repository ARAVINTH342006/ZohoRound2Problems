package com.java.practice;

import java.util.*;

public class MergeSort {
    public static void main(String[] args) {
        List<Integer> lst1=new ArrayList<>();
        int[] lst={5,4,1,0,6,0,0};
        System.out.println(Arrays.toString(lst));
        mergerSort(0,lst.length-1,lst);
        System.out.println(Arrays.toString(lst));
    }
    public static void mergerSort(int low,int high,int[] lst){
        if(low>=high) return;
        int mid=low+(high-low)/2;
        mergerSort(0,mid,lst);
        mergerSort(mid+1,high,lst);
        merge(low,high,mid,lst);
    }
    public static void merge(int low,int high,int mid,int[] lst) {
        List<Integer> temp = new ArrayList<>();
        int l = low;
        int r = mid + 1;
        while (l <= mid && r <= high) {
            if (lst[l] < lst[r]) {
                temp.add(lst[l]);
                l++;
            } else {
                temp.add(lst[r]);
                r++;
            }
        }
        while (l <= mid) {
            temp.add(lst[l]);
            l++;
        }
        while (r <= high) {
            temp.add(lst[r]);
            r++;
        }
        for (int i = low; i <= high; i++) {
            lst[i]=temp.get(i-low);
        }
    }
}
