package com.java;

import java.util.*;

public class BandProblem {
    public static void dfs1(int i,int j,char[][] grid,int[][] count,char value){
        if((i>0 && grid[i-1][j]!='.' && value==grid[i-1][j] || i>1 && '2'==grid[i-1][j] && value==grid[i-2][j]) && count[i-1][j]==0){
            count[i-1][j]++;
            dfs1(i-1,j,grid,count,value);
        }
        if((i<grid.length && grid[i+1][j]!='.' && value==grid[i+1][j] || i<grid.length-1 && '2'==grid[i+1][j] && value==grid[i+2][j]) && count[i+1][j]==0){
            count[i+1][j]++;
            dfs1(i+1,j,grid,count,value);
        }
        if((j>0 && grid[i][j-1]!='.' && value==grid[i][j-1] || j>1 && '2'==grid[i][j-1] && value==grid[i][j-2]) && count[i][j-1]==0){
            count[i][j-1]++;
            dfs1(i,j-1,grid,count,value);
        }
        if((j<grid[0].length && grid[i][j+1]!='.' && value==grid[i][j+1] || j<grid[0].length-1 && '2'==grid[i][j+1] && value==grid[i][j+2]) && count[i][j+1]==0){
            count[i][j+1]++;
            dfs1(i,j+1,grid,count,value);
        }
    }
    public static void dfs2(int i,int j,char[][] grid,int[][] count,char value,int[] locked,boolean[][] visited) {
        if (i > 0 && grid[i - 1][j] != '.' && value == grid[i - 1][j] && (count[i-1][j]==0 || count[i-1][j]==1) && visited[i-1][j]) {
            if(++count[i-1][j]==2){
                locked[0]++;
            }
            visited[i-1][j]=true;
            dfs2(i-1,j,grid,count,value,locked,visited);
        }
        if (i < grid.length && grid[i + 1][j] != '.' && value == grid[i + 1][j] && (count[i+1][j]==0 || count[i+1][j]==1) && visited[i+1][j]) {
            if(++count[i+1][j]==2){
                locked[0]++;
            }
            visited[i+1][j]=true;
            dfs2(i+1,j,grid,count,value,locked,visited);
        }
        if (j > 0 && grid[i][j - 1] != '.' && value == grid[i][j - 1] && (count[i][j-1]==0 || count[i][j-1]==1) && visited[i][j-1]) {
            if(++count[i][j-1]==2){
                locked[0]++;
            }
            visited[i][j-1]=true;
            dfs2(i,j-1,grid,count,value,locked,visited);
        }
        if (j < grid[0].length && grid[i][j + 1] != '.' && value == grid[i][j + 1] && (count[i][j+1]==0 || count[i][j+1]==1) && visited[i][j+1]) {
           if(++count[i][j+1]==2){
               locked[0]++;
           }
           visited[i][j+1]=true;
           dfs2(i,j+1,grid,count,value,locked,visited);
        }
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        char[][] grid=new char[n][n];
        for(int i=0;i<n;++i){
            for(int j=0;j<n;++j){
                grid[i][j]=scan.next().charAt(0);
            }
        }
        int[][] count=new int[grid.length][grid[0].length];
        int[] locked={0};
        boolean[][] visited=new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;++i){
            for(int j=0;j<grid[0].length;++j){
                if(grid[i][j]=='1' && count[i][j]==0){
                    count[i][j]++;
                    dfs1(i,j,grid,count,'1');
                }
                else if(grid[i][j]=='2' && count[i][j]==0){
                    count[i][j]++;
                    visited[i][j]=true;
                    dfs2(i,j,grid,count,'2',locked,visited);
                }
            }
        }
        if((locked[0] & 1)==0){
            System.out.println("Impossible");
        }
        else{
            System.out.println("Possible");
        }
    }
}
