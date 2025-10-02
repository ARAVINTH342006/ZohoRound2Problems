package com.java.practice;
import java.util.*;
public class HashingProblem {
    public static void main(String[] args) {
        //GROUP STRING BY FIRST LETTER
        HashMap<Character,List<String>> map=new HashMap<>();
        String[] words={"apple","ant","banana","bat","cat"};
        for(String str:words){
            char c=str.charAt(0);
            map.merge(c,new ArrayList<>(List.of(str)),(oldlist,newlist)->{
                oldlist.addAll(newlist);
                return oldlist;
            });
        }
        List<List<String>> lst=new ArrayList<>();
        for (Character c:map.keySet()){
            lst.add(new ArrayList<>(map.get(c)));
        }
        System.out.println(lst);
   }
}
