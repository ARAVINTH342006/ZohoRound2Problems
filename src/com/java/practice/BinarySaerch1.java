package com.java.practice;

public class BinarySaerch1 {
    public static void main(String[] args) {
        int[] arr={4,5,6,7,0,1,2};
        int len=arr.length;
        int x=2;
        //boolean result=searchInRotated2(0,len-1,arr,x);
        //System.out.println(result);
        int result=minInRotatedSortedArray(arr);
        System.out.println(result);

    }
    public static int lowerBound(int low,int high,int[] arr,int x){
        int store=high+1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]>=x){
                store=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return store;
    }
    public static int upperBound(int low,int high,int[] arr,int x){
        int store=high+1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]>x){
                store=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return store;
    }
    public static int searchInRotated(int low,int high,int[] arr,int x){
        while(low<=high){

            int mid=low+(high-low)/2;

            if(arr[mid]==x) return mid;

            if(arr[low]<=arr[mid]){
                if(arr[low]<=x && x<=arr[mid]){
                    high=mid-1;
                }
                else {
                    low=mid+1;
                }
            }
            else{
                if(arr[mid]<=x && x<=arr[high]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        return -1;
    }
    public static boolean searchInRotated2(int low,int high,int[] arr,int x){
        while(low<=high){

            int mid=low+(high-low)/2;

            if(arr[mid]==x) return true;

            if(arr[low]==arr[mid] && arr[mid]==arr[high]){
                low+=1;
                high-=1;
                continue;
            }

            if(arr[low]<=arr[mid]){
                if(arr[low]<=x && x<=arr[mid]){
                    high=mid-1;
                }
                else {
                    low=mid+1;
                }
            }
            else{
                if(arr[mid]<=x && x<=arr[high]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        return false;
    }
    public static int minInRotatedSortedArray(int[] arr){

        int low=0;

        int high=arr.length-1;

        int ans=Integer.MAX_VALUE;
        while(low<=high){

            int mid=low+(high-low)/2;

            if(arr[low]<=arr[mid]){
                if(ans>arr[low]) {
                    ans = arr[low];
                }
                low=mid+1;
            }

            else{
                if(ans>arr[mid]) {
                    ans = arr[mid];
                }
                high=mid-1;
            }
        }
        return ans;
    }
}
