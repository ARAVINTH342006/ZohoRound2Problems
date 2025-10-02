package com.java;

import java.util.*;

public class sum3 {
    public static void main(String[] args) {
        int[] nums={-1,-0,1,2,-2};
        Arrays.sort(nums);
        List<List<Integer>> result=new ArrayList<>();
        for(int i=0;i<nums.length-2;++i){
            int target=-nums[i];
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                if(nums[j]+nums[k]==target){
                    List<Integer> lst=new ArrayList<>();
                    lst.add(nums[i]);
                    lst.add(nums[j]);
                    lst.add(nums[k]);

                    result.add(lst);
                    j++;
                    k--;

                    while(j<k && nums[k]==nums[k+1]){
                        k--;
                    }
                    while(j<k && nums[j]==nums[j-1]){
                        j++;
                    }
                }
                else if(nums[j]+nums[k]<target){
                    j++;
                }
                else{
                    k--;
                }
            }
        }
        System.out.println(result);
    }
}
class Sum{
    public static void main(String[] args) {
        int[] nums={-1,2,1,-4};
        int target=1;
        int min=0;
        for(int i=0;i<nums.length-2;++i){
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(target-sum==0){
                    System.out.println(0);
                    return;
                }
                min=Math.min(Math.abs(target-sum),min);
                j++;
                k--;
            }
        }
        System.out.println(min);
    }
}
