package com.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueen {
    public static void main(String[] args) {
        int n=4;
        List<List<Character>> list=new ArrayList<>();
        for(int i=0;i<n;++i){
            list.add(new ArrayList<>());
            for(int j=0;j<n;++j){
                list.get(i).add('.');
            }
        }
        List<List<String>> result=new ArrayList<>();
        queenPlace(0,list,n,result);
        System.out.println(result);
    }
    public static void queenPlace(int col,List<List<Character>> list,int n,List<List<String>> result){
        if(n==col){
            List<String> lst=new ArrayList<>();
            for(int i=0;i<n;++i){
                StringBuilder str=new StringBuilder();
                for(int j=0;j<n;j++){
                    str.append(list.get(i).get(j));
                }
                lst.add(str.toString());
            }
            result.add(lst);
            return;
        }
        for(int row=0;row<n;++row){
            list.get(row).set(col,'Q');
            if(check(row,col,list)){
                queenPlace(col+1,list,n,result);
            }
            list.get(row).set(col,'.');
        }
    }
    public static boolean check(int row,int col,List<List<Character>> lst){
        for(int i=col-1;i>=0;i--){
            if(lst.get(row).get(i)=='Q') return false;
        }
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(lst.get(i).get(j)=='Q') return false;
        }
        for(int i=row+1,j=col-1;i<lst.size() && j>=0;i++,j--){
            if(lst.get(i).get(j)=='Q') return false;
        }
        return true;
    }
}
