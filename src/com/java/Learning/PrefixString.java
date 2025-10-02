package com.java.Learning;
import java.util.*;
public class PrefixString {
    public static void main(String[] args) {
        String str="applemangolemonorange";
        String[] strings={"apple","mango","lemon","o","guavaa","cherry"};

        int i=0;
        int j=0;
        while(i<str.length()){
            int len= strings[j].length();
            if(i+len>str.length()){
                System.out.println(true);
                return;
            }
            if(!str.substring(i,i+len).equals(strings[j])){
                System.out.println(false);
                return;
            }
            i=i+len;
            j++;
        }
        System.out.println(i==str.length());
    }
}
class SingleSwap{
    public static void main(String[] args) {
        String str="9990809";
        char[] ch=str.toCharArray();

        for(int i=0;i<ch.length;++i){
            int position=i;
            char max=ch[i];
            boolean bool=false;
            for(int j=0;j<ch.length;++j){
                if(max<ch[j]){
                    max=ch[j];
                    position=j;
                    bool=true;
                }
            }
            if(bool){
                char temp=ch[position];
                ch[position]=ch[i];
                ch[i]=temp;
                break;
            }
        }
        System.out.println(new String(ch));
    }
}
class DeCode{
    public static void main(String[] args) {
        String s="100[leetcode]";
        Stack<String> st=new Stack<>();
        for(int i=s.length()-1;i>=0;--i){
            if(s.charAt(i)=='['){
                StringBuilder sb=new StringBuilder();
                while(!st.isEmpty() && !st.peek().equals("]")){
                    sb.append(st.pop());
                }
                if(!st.isEmpty()) st.pop();
                st.push(sb.toString());
            }
            else if(isDigit(s.charAt(i))){
                String digit="";
                int k=i;
                while(i!=0 && isDigit(s.charAt(k-1))){
                    digit=s.charAt(k)+digit;
                    k--;
                    i-=1;
                }
                if(isDigit(s.charAt(k))){
                    digit=s.charAt(k)+digit;
                }

                StringBuilder sb=new StringBuilder();
                String str=st.pop();
                for(int j=0;j<Integer.parseInt(digit);++j){
                    sb.append(str);
                }
                st.push(sb.toString());
            }
            else{
                st.push(String.valueOf(s.charAt(i)));
            }
        }

        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        System.out.println(sb.toString());
    }
    public static boolean isDigit(char c){
        return c>='0' && c<='9';
    }
}
