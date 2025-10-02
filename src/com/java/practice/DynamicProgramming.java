package com.java.practice;

import java.util.Scanner;

public class DynamicProgramming {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        int m = scan.nextInt();
        int n = scan.nextInt();

        int[][] arr={{20,10,5,6},
                {3,2,1,9},
                {8,7,4,10},
                {5,50,3,2},
                {5,10,40,10}};

        int[][] dp=new int[m][n];

        dp[0][0]=arr[0][0];

        for(int r=1 ; r < m; ++r){
            dp[r][0]=dp[r-1][0]+arr[r][0];
        }
        for(int c=1 ; c < n ; ++c){
            dp[0][c]=dp[0][c-1]+arr[0][c];
        }

        for(int r=1;r<m;++r){
            for(int c=1;c<n;++c){
                dp[r][c]=Math.max(dp[r-1][c] ,dp[r][c-1])+arr[r][c];
            }
        }

        System.out.println(dp[m-1][n-1]);


        int[] house={10,100,150,20,60,5,75};
        int[] dp1=new int[house.length];

        dp1[0]=house[0];
        dp1[1]=house[1];

        for(int i=2;i<house.length;++i){
            dp1[i]=Math.max(dp1[i-1],dp1[i-2]+house[i]);
        }
        System.out.println(dp1[house.length-1]);
    }
}
