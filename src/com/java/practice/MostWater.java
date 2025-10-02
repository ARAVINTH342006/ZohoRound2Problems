package com.java.practice;

import java.util.*;

public class MostWater {
    public static void main(String[] args) {
//        int[] height={1,8,6,2,5,4,8,3,7};
//        int i=0;
//        int j=height.length-1;
//        int maxArea=Integer.MIN_VALUE;
//        while(i<j){
//            maxArea=Math.max(maxArea,(j-i)*Math.min(height[i],height[j]));
//
//            if(height[i]<height[j]){
//                ++i;
//            }
//            else{
//                --j;
//            }
 //       }
//        Map<String,Character> m1=new HashMap<>();
//        Map<String,Character> m2=new HashMap<>();
//        for(int i=1;i<=26;++i){
//            if(i>=10){
//                m2.put(String.valueOf(i),(char)(96+i));
//            }
//            else{
//                m1.put((String.valueOf(i)),(char)(96+i));
//            }
//        }
//        String str="10#14#11";
//        StringBuilder sb=new StringBuilder();
//        for(int i=str.length()-1;i>=0;--i){
//            if(str.charAt(i)=='#' && i>=2){
//                String s=str.substring(i-2,i);
//                sb.append(m2.get(s));
//                i-=2;
//            }
//            else{
//                String s1=String.valueOf(str.charAt(i));
//                sb.append(m1.get(s1));
//            }
//        }
//        System.out.println(sb.reverse().toString());

        String s="RLRRLLRLRL";
        int count=0;
        int l=0;
        int r=0;
        int len=s.length();
        int count1=0;
        int count2=0;
        while(r<len && l<len){
            if(s.charAt(r)=='R') ++count1;
            if(s.charAt(r)=='L') ++count2;
            if(count1==count2){
                count++;
                while((count1!=0 || count2!=0)  && l<len){
                    if(s.charAt(r)=='R') --count1;
                    else --count2;
                    ++l;
                }
            }
            ++r;
        }
        System.out.println(count);
    }
}
