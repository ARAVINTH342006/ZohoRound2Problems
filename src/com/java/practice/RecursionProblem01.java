package com.java.practice;

public class RecursionProblem01 {
    public static void main(String[] args) {
        int[] arr={1,2,3};
        int k=3;
        int result=target_sum_count(0,arr,k);
        System.out.println(result);
    }
    public static int target_sum_count(int i,int[] arr,int target){
        if(i==arr.length){
            if(target==0){
                return 1;
            }
            return 0;
        }
        target=target-arr[i];
        int l=target_sum_count(i+1,arr,target);
        target=target+arr[i];
        int r=target_sum_count(i+1,arr,target);
        return l+r;
    }
}
