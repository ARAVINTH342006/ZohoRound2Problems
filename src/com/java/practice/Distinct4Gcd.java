package com.java.practice;

import java.util.ArrayList;
import java.util.*;

public class Distinct4Gcd {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int N=scan.nextInt();
        List<List<Integer>> lst=new ArrayList<>();
        for(int r=0;r<N;++r){
            int cnt=scan.nextInt();
            int lmt_max=scan.nextInt();
            List<Integer> l=new ArrayList<>();
            for(int c=0;c<cnt;++c){
                l.add(scan.nextInt());
            }
            lst.add(l);
        }
        System.out.println(lst);
        int count=0;
        for(List<Integer> l1:lst){
            boolean[] freq=new boolean[l1.size()];
            List<Integer> l2=new ArrayList<>();
            for(int i=0;i<l1.size();++i){
                if(!freq[i]){
                    for(int j=i+1;j<l1.size();++j){
                        if(gcd(l1.get(i),l1.get(j))==1 && !freq[j]){
                            l2.add(i+1);
                            l2.add(j+1);
                            count+=2;
                            freq[i]=true;
                            freq[j]=true;
                            break;
                        }
                    }
                }

            }
            if(count==4){
                System.out.println(l2);
            }
            else{
                System.out.println(0);
            }
        }
    }
    public static int gcd(int a,int b){
        return (b==0) ? a : gcd(b,a%b);
    }
}
