package com.java.practice;

import java.util.ArrayList;
import java.util.Collection;
import java.util.*;
import java.util.Scanner;

public class Bitwise {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=6;
        //power2(n);
        //isPow2(n);
//        int k=3;
//        lastBit(n,k);
        String str=scan.next();
        int count=scan.nextInt();
       int len=(1<<count)-1;
         int t=12;
         int[] arr={5,4,8,6,2,12};
//        CarCapacity(n,arr,t);
       combination(count,len,str);
//        combination_two_vowel();
        //RefreJersyNumber(scan);
        //twoRefre(scan);
        //threePlayerOneCouch(scan);

    }
    public static void power2(int n){
        for(int i=0;i<=n;++i){
            System.out.print((1<<i)+" ");
        }
    }
    public static void isPow2(int n){
        while(n%2==0){
            n/=2;
        }
        System.out.println(n==1 ? "yes" : "no");
       // System.out.println(((n & (n-1))==0) ? "yes" :"no");
    }
    public static void lastBit(int n,int k){
        System.out.println((n & (1<<k-1))!=0 ? "yes" : "no");
    }
    public static void combination(int count,int len,String str){
        List<String> lst=new ArrayList<>();
        for(int i=1;i<=len;i++) {
            StringBuilder st = new StringBuilder();
            for (int j = 0; j < count; j++) {
                if (((1 << j) & i) != 0) {
                    st.append(str.charAt(j));
                }
            }
            lst.add(st.toString());
        }
    }
    public static void CarCapacity(int n,int[] arr,int t){
        int count=0;
        List<List<Integer>> l=new ArrayList<>();
        for(int i=1;i<(1<<arr.length);i++){
            int sum=0;
            List<Integer> lst=new ArrayList<>();
            for(int j=0;j<arr.length;j++){
                if(((1<<j) & i)!=0) {
                    sum+=arr[j];
                    lst.add(arr[j]);
                }
            }
            if(sum==t){
                l.add(lst);
                ++count;
            }
        }
        System.out.println(count);
        System.out.println(l);
    }
    public static void combination_two_vowel(){
        String str=new Scanner(System.in).next();
        int total_vowel_count=0;
        for(int i=0;i<str.length();i++){
            if(check(str.charAt(i))){
                ++total_vowel_count;
            }
        }
        Set<String> s=new HashSet<>();
        for(int cnt=1 ; cnt<(1<<str.length()) ; ++cnt){
            StringBuilder st=new StringBuilder();
            int vowelCount=0;
            for (int os = 0; os < str.length(); os++) {
                if((cnt & (1<<os))!=0){
                    if(check(str.charAt(os))) ++vowelCount;
                    st.append(str.charAt(os));
                }
            }
            if(vowelCount==total_vowel_count){
                if(!s.contains(st)){
                    s.add(st.toString());
                    System.out.println(st);
                }
            }
        }
        System.out.println(s);
    }
    public static boolean check(char c){
        return c=='a' || c=='A' || c=='e' || c=='E' || c=='i' || c=='I' || c=='o' || c=='O' || c=='u' || c=='U';
    }
    public static void RefreJersyNumber(Scanner scan){
        StringBuilder sb=new StringBuilder("b");
        System.out.println(sb.indexOf("b"));
        int n= scan.nextInt();
        int[] totalTeamJersyNumber=new int[2*n+1];

        for(int index=0;index<(2*n+1);++index){
            totalTeamJersyNumber[index]= scan.nextInt();
        }

        int refreJerseNo=0;
        for(int jerse : totalTeamJersyNumber){
            refreJerseNo^=jerse;
        }

        System.out.println(refreJerseNo);
    }
    public static void twoRefre(Scanner scan){
        int n=scan.nextInt();
        int[] playerAndRefre=new int[2*n+2];

        for(int index=0; index<2*n+2; ++index){
            playerAndRefre[index]= scan.nextInt();
        }

        int zeros=0;
        int ones=0;

        int xor=0;
        for(int players_refre : playerAndRefre){
            xor^=players_refre;
        }
        int check_bit=0;
        while((xor & (1<<check_bit))==0){
            check_bit++;
        }
        System.out.println(check_bit);

        for (int players_refre  : playerAndRefre) {
            if(((1<<check_bit) & players_refre) !=0){
                ones^=players_refre;
            }
            else zeros^=players_refre;
        }

        System.out.println(zeros>ones ? ones+" "+zeros : zeros+" "+ones);
    }

    public static void threePlayerOneCouch(Scanner scan){
        int n=scan.nextInt();

        int[] playerAndCouch=new int[3*n+1];

        for(int i=0;i<3*n+1;i++){
            playerAndCouch[i]= scan.nextInt();
        }

        int one=0;
        int two=0;
        for(int pac:playerAndCouch){
            one=((one^pac) & ~two);
            two=((two^pac) & ~one);
        }
        System.out.println(one);
    }
}
