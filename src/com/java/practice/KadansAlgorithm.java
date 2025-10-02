package com.java.practice;

public class KadansAlgorithm {
    public static void main(String[] args) {
        int[] arr={10,20,-40,5,30,15,-20,60,-5};
        int maxSum=arr[0];
        int currSum=0;

        for(int i=0;i<arr.length;++i){
            currSum+=arr[i];
            maxSum=Math.max(maxSum,currSum);
            if(currSum<0) currSum=0;
        }
        System.out.println(maxSum);
    }
}
