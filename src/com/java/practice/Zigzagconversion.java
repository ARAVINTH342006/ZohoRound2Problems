package com.java.practice;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class Zigzagconversion {
    public static void main(String[] args) {
          zigzag("PAHNAPLSIIGYIR",3);
//        Scanner scan=new Scanner(System.in);
//        int n=scan.nextInt();
//        int k=scan.nextInt();
//        List<Integer> lst=new ArrayList<>();
//        for(int i=0;i<n;i++){
//            lst.add(scan.nextInt());
//        }
//        System.out.println(maxMin(k,lst));
        //System.out.println();
//        String st="paypalishring";
//
//        int row_no=3;
//
//        int len=st.length();
//
//        int col_no=len/2+1;
//
//        int[][] arr=new int[row_no][col_no];
//
//        int row=0;
//        int col=0;
//
//        int track=0;
//        boolean allow=true;
//        while(true){
//            if(track==len) break;
//            if(allow){
//                arr[row][col]=st.charAt(track);
//                track++;
//                row++;
//            }
//            if(!allow){
//                arr[row][col]=st.charAt(track);
//                track++;
//                row--;
//                col++;
//            }
//            if(row==row_no){
//                allow=false;
//                row-=2;
//                col++;            }
//            if(row==-1){
//                allow=true;
//                row+=2;
//            }
//        }
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//                if(arr[i][j]!=0)
//                  System.out.print((char) arr[i][j]);
//            }
//        }


    }
    public static int maxMin(int k, List<Integer> arr) {
        // Write your code here
        Collections.sort(arr);
        int result=Integer.MAX_VALUE;
        for(int i=0;i<=arr.size()-k;i++){
            if(result>arr.get(i+k-1)-arr.get(i)){
                result=arr.get(i+k-1)-arr.get(i);
            }
        }
        return result;
    }
    public static void zigzag(String s,int k){
        List<List<Character>> lst=new ArrayList<>();
        for(int i=0;i<k;++i){
            lst.add(new ArrayList<>());
        }
        int r=0;
        int c=0;
        boolean down=true;
        int p=0;
        while(p<s.length()){
            if(r==k-1 || (r==0 && c!=0)) down=!down;
            if(down){
                List<Character> l=lst.get(r);
                l.add(s.charAt(p));
                r++;
            }
            if(!down){
                List<Character> l=lst.get(r);
                l.add(s.charAt(p));
                r--;
                c++;
            }
            p++;
        }
        for(List<Character> l:lst){
            for(char c1:l){
                System.out.print(c1);
            }
        }
    }
}
