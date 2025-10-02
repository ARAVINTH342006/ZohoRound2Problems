package com.java.practice;

import java.util.*;

public class Permutation1 {
    public static void main(String[] args) {
        List<List<Integer>> rs=new ArrayList<>();
        List<Integer> lst=new ArrayList<>();
        int[] arr={1,2,3};
        boolean[] freq=new boolean[arr.length];
        fun(0,arr.length,arr,lst,rs,freq);
        System.out.println(rs);
        String str="hi";
        System.out.println(str.indexOf('h'));
    }
    public static void fun(int i,int len,int[] arr,List<Integer> lst,List<List<Integer>> rs,boolean[] freq){
        if(lst.size()==len){
            rs.add(new ArrayList<>(lst));
            return;
        }
        for (int j = 0; j < len; j++) {
            if(!freq[j]){
                lst.add(arr[j]);
                freq[j]=true;
                fun(i+1,len,arr,lst,rs,freq);
                lst.remove(lst.size()-1);
                freq[j]=false;
            }
        }
    }


}

class Substring{
    public static void main(String[] args) {
        String s = "foobarfoobar";
        String[] words = {"foo","bar"};
        List<StringBuilder> result=new ArrayList<>();
        List<String> lst=new ArrayList<>();
        boolean[] bool=new boolean[words.length];
        permutation(0,words,result,lst,bool);
        List<Integer> store=new ArrayList<>();
        System.out.println(result);
        for(int i=0;i<result.size();++i){
            String s2=result.get(i).toString();
            int j=0;
            while(j<s.length()){
                int r=s.substring(j,s.length()).indexOf(s2);
                boolean count=false;
                if(r>=0 && !store.contains(r)) {
                    count=true;
                    store.add(r);
                    j=r+1;
                    continue;
                }
                if(count) r++;
                else break;
            }
        }
        System.out.println(store);
    }
    public static void permutation(int index,String[] words,List<StringBuilder> result,List<String> lst,boolean[] bool){
        if(index==words.length){
            if(lst.size()==words.length){
                StringBuilder str=new StringBuilder();
                for(String s:lst){
                    str.append(s);
                }
                result.add(str);
            }
            return;
        }
        for(int i=0;i<words.length;++i){
            if(!bool[i]){
                lst.add(words[i]);
                bool[i]=true;
                permutation(index+1,words,result,lst,bool);
                bool[i]=false;
                lst.remove(lst.size()-1);
            }
        }
    }
}
class FindAnagram{
    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        List<Integer> result=new ArrayList<>();
        int[] freq=new int[256];
        for(char ch:p.toCharArray()){
            freq[ch]++;
        }
        int r=0;
        int l=0;
        int count=0;
        boolean bool=false;
        while(r<s.length()){
            if(freq[s.charAt(r)]>0){
                count++;
            }
            freq[s.charAt(r)]--;
            if(count>=p.length()){
                bool=true;
                result.add(l);
                if(freq[s.charAt(l)]>=0){
                    freq[s.charAt(l)]++;
                    count--;
                }
                l++;
                r++;
                continue;
            }
            r++;
            if(bool){
                if(freq[s.charAt(l)]==0){
                    freq[s.charAt(l)]++;
                    count--;
                }
                l++;
            }

        }
        System.out.println(result);
        System.out.println(Arrays.toString(freq));
    }
}