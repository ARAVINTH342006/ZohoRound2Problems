package com.java.practice;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Practice {
    public static void main(String[] str){
        int a=9;
        int b=2;
//        System.out.println(1<<2);
//        System.out.println(b & 2);
//        a=a^b^(b=a);
//        a=a+b;
//        b=a-b;
//        a=a-b;
//        System.out.println(a+" "+b);

//         if(((a>>2) & 1) != 0){
//             System.out.println("set");
//         }
//         else{
//             System.out.println("not set");
//         }

//         int[] arr={1,1,2,3,3,4,5,5,4};
//         int result=0;
//         for (int i = 0; i < arr.length; i++) {
//            result^=arr[i];
//         }
//        System.out.println(result);
//        System.out.println((a & ~(1<<b)));
//        System.out.println(1<<2);
//
//        int start=3;
//        int goal=5;
//        int cnt=0;
//        int result=start^goal;
//
//        for (int i = 0; i < 31; i++) {
//            if((result & (1<<i))!=0){
//                cnt++;
//            }
//        }
//
//        System.out.println(cnt);
//        Stack<Character> st1=new Stack<>();
//        String s="(({()}))";
//        for (char i:s.toCharArray()) {
//            if(i=='(') st1.add(')');
//            else if (i=='{') {
//                st1.add('}');
//            } else if (i=='[') {
//                st1.add(']');
//            } else if (st1.isEmpty() || st1.pop() != i) {
//                System.out.println("not balanced");
//                return;
//            }
//        }
//
//        if (st1.isEmpty()) {
//            System.out.println("balanced");
//        } else {
//            System.out.println("not balanced");
//        }

    }
}
class Calender{
    public static void main(String[] args) {
        char[] date="03/12/2005".toCharArray();
        int add_day=365;
        int day=(date[0]-48)*10+(date[1]-48);
        int month=(date[3]-48)*10+(date[4]-48);
        int year=(date[6]-48)*1000+(date[7]-48)*100+(date[8]-48)*10+(date[9]-48);
        int[] month_days={31,28,31,30,31,30,31,31,30,31,30,31};
        while(add_day>0){
            int day_left= month_days[month-1] - day+1;
            if(add_day>day_left){
                add_day-=day_left;
                day=1;
                ++month;
                if(month>12){
                    year++;
                    month=1;
                }
            }
            else{
                day+=add_day;
                add_day=0;
            }
        }
        System.out.println("0"+day+"/"+month+"/"+year);
    }
}

