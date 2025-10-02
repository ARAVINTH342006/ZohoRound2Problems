package com.java.practice;

public class StringProblems {
    public static void main(String[] args) {
        String s1="malayalam";
//        String s2="manager";

        int Rlen=s1.length();
        //int Clen=s2.length();

        int[][] grid=new int[Rlen][Rlen];

//        int max=0;

        longestPalindrome(grid,s1);
//        for(int r=1; r<=Rlen ; ++r){
//            for(int c=1 ; c<=Rlen ; ++c){
//                if(s1.charAt(r-1)==s2.charAt(c-1)){
//                    grid[r][c]=grid[r-1][c-1]+1;
//                    max=Math.max(max,grid[r][c]);
//                }
//            }
//        }
//
//        System.out.println(max);
    }
    public static void longestPalindrome(int[][] grid,String s1){
        int Rlen= grid.length;
        int Clen= grid[0].length;
        int max=0;

        for(int r=0 ; r< Rlen ; ++r){
            grid[r][r]=1;
        }

        int r=0;
        int c=1;

        while(r<Rlen && c<Clen){
            if(s1.charAt(r)==s1.charAt(c) && grid[r][c-1]==1){
                grid[r][c]=1;
            }
            ++r;
            ++c;
        }
        int store1=2;
        for(int i=0;i<Rlen;++i){
            int j=store1;
            int store=0;
            while(store<Rlen && j<Clen){
                if(s1.charAt(store)==s1.charAt(j) && grid[store+1][j-1]==1){
                    grid[store][j]=1;
                    max=Math.max(max,j+1);
                }
                ++store;
                ++j;
            }
            ++store1;
        }
        System.out.println(max);
    }
}
