package com.java.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.List;
import java.lang.Object;

public class Probelm1 {
    public static void main(String[] args) {
        int[] arr={16,17,4,3,5,2};
        int length=arr.length;
        if(length==1){
            System.out.println(arr[0]);
            return;
        }
        int max=arr[length-1];
        for (int i = length-2; i >= 0; i--) {
            if(max<arr[i]){
                max=arr[i];
            }
            else{
                arr[i]=Integer.MAX_VALUE;
            }
        }
        for(int element : arr){
            if(element!=Integer.MAX_VALUE){
                System.out.print(element+" ");
            }
        }
    }
}
class Problem2{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int length= arr.length;
        for (int i = 0; i < length/2 ; i++) {
            int element = arr[i]+arr[(length-i)-1] ;
            arr[i]=element;
            arr[length-i-1]=element;
        }
        System.out.println(Arrays.toString(arr));
    }
}
class problem3{
    public static void main(String[] args) {
        char[] arr={'a','b','c','d','e','f','g','h','i'};
        int k=2;

        if(k==1){
            System.out.println(Arrays.toString(arr));
            return;
        }
        
        int i=0;
        int j=0;
        int length = arr.length;
        while(j < length){
            int len=(j-i)+1;
            if(len==k){
                swap(i,j,arr);
                i=j+k+1;
                j=j+k+1;
            }
            j++;
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void swap(int start,int end,char[] arr){
        for (int i = start,j=end; i <j ; i++,j--) {
           char temp=arr[i];
           arr[i]=arr[j];
           arr[j]=temp;
        }
    }
}

class Problem4{
    public static void main(String[] args) {
        int n=new Scanner(System.in).nextInt();
        call(n);
    }
    public static void call(int n){
        System.out.println(1);
        String store="1";
        for(int i=1;i<n;i++){
            String new_Store="";
            int count=1;
            char c=store.charAt(0);
            for (int j = 1; j < store.length(); j++) {
                if(c != store.charAt(j)){
                    System.out.print(count+" "+c+" ");
                    new_Store+=""+count+""+c;
                    c=store.charAt(j);
                    count=1;
                }
                else{
                    count++;
                }
            }
            System.out.print(count+" "+c+" ");
            new_Store+=""+count+""+c;
            System.out.println();
            store=new_Store;
        }
    }
}
class Solution1 {
    public static String longestPalindrome(String s) {
        int start=0;
        int end=s.length()-1;
        int max=0;
        int store1=0;
        int store2=end;
        while(start<=end){
            while(start<=end){
                if(check_Palindrome(s,start,end)){
                    int len=(end-start)+1;
                    if(max<len){
                        max=len;
                        store1=start;
                        store2=end;
                    }
                }
                end--;
            }
            start++;
            end=s.length()-1;
        }
        return s.substring(store1,store2+1);
    }
    public static boolean check_Palindrome(String s,int start,int end){
        for(int i=start,j=end;i<j;i++,j--){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("abcda"));
    }
}
class MargeInterval{
    public static void main(String[] args) {
        int[][] arr={{5, 10},
                {1, 3},
                {2, 6},
                {15, 18},
                {17, 20},
                {8, 11},
                {25, 30},
                {22, 27},
                {28, 35},
                {50, 60},
                {59, 70},
                {65, 75},
                {80, 90},
                {85, 95}};
        List<List<Integer>> lst=new ArrayList<>();
        List<Integer> lst1=new ArrayList<>();
        lst1.add(arr[0][0]);
        lst1.add(arr[0][1]);
        lst.add(lst1);
        int row_length= arr.length;
        int i=1;
        int j=0;
        while(i<row_length){
            boolean merge=false;
            while (j< lst.size()){
                List<Integer> lst2=lst.get(j);
                if(lst2.get(0)<=arr[i][0] && lst2.get(1)>=arr[i][0]){
                     lst2.set(1,arr[i][1]);
                     merge=true;
                     break;
                }
                j++;
            }
            if(!merge){
                List<Integer> lst3=new ArrayList<>();
                lst3.add(arr[i][0]);
                lst3.add(arr[i][1]);
                lst.add(lst3);
            }
            i++;
        }
        System.out.println(lst);
    }

}
class Remove_Consecutive_DuplicateCharacter{
    public static void main(String[] args) {
        String s="geeksforgeeks";
//        boolean[] characters=new boolean[26];
//        int len_String=s.length();
//        for(char character: s.toCharArray()){
//            if(!characters[character-'a']){
//                System.out.print(character);
//                characters[character-'a']=true;
//            }
//        }
        int len_String=s.length();
        if(len_String==0){
            return;
        }
        char store=s.charAt(0);
        System.out.print(store);
        int i=1;
        while(i<len_String){
            char character=s.charAt(i);
            if(character==store){
                i++;
            }
            else{
                store=character;
                System.out.print(character);
                i++;
            }
        }
    }
}