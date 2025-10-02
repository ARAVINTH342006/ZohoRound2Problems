package com.java.zoho.round2;

import java.util.*;
public class StringProblem {
    public static void main(String[] args) {
        String string="1221";
        List<String> result=new ArrayList<>();
        StringBuilder currentChar=new StringBuilder();
        char[] charArray=new char[26];
        for (int i = 0; i < 26; i++) {
            charArray[i]=(char)(65+i);
        }
        generateAllPossibleValues(0,string,charArray,currentChar,result);
        System.out.println(result);
    }
    public static void generateAllPossibleValues(int index,String string,char[] charArray,StringBuilder currentChar,List<String> result){
        if(index==string.length()){
            result.add(currentChar.toString());
            return;
        }
        currentChar.append(charArray[Integer.valueOf(string.charAt(index)-'0')-1]);
        generateAllPossibleValues(index+1,string,charArray,currentChar,result);
        currentChar.deleteCharAt(currentChar.length()-1);
        if(index<=string.length()-2){
            int currentValue=Integer.valueOf(string.substring(index,index+2));
            if(currentValue<=26){
                currentChar.append(charArray[currentValue-1]);
                generateAllPossibleValues(index+2,string,charArray,currentChar,result);
                currentChar.deleteCharAt(currentChar.length()-1);
            }
        }

    }
}
