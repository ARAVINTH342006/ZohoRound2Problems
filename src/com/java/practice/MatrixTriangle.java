package com.java.practice;

import java.util.Scanner;

public class MatrixTriangle {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int M=scan.nextInt();
        int N=scan.nextInt();

        int[][] matrix=new int[M][M];
        for(int i=0;i<M;++i){
            for(int j=0;j<M;++j){
                matrix[i][j]=scan.nextInt();
            }
        }
        int row=-1;

        for(int r=0;r<M;++r){
            int count=0;
            for(int c=0;c<M;++c){
                if(matrix[r][c]==N){
                    ++count;
                }
            }
            if(count==M){
                row=r;
                break;
            }
        }

        int l=1;
        int r=M-2;

        while(row>0 && l<=r){
            if(matrix[row-1][l]!=N && matrix[row-1][r]!=N){
                System.out.println("no");
                return;
            }
            --row;
            ++l;
            --r;
        }
        System.out.println(row==0 ? "yes" : "no");
    }
}
