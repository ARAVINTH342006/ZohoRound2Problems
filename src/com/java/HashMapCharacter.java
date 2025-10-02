package com.java;

import java.io.*;
import java.util.*;

public class HashMapCharacter {
    public static void main(String[] args) {
//        Map<Character,int[]> map=new HashMap<>();
//        map.put('a',new int[26]);
//        map.put('b',new int[26]);
//
//        map.get('a')[0]=1;
//        System.out.println(Arrays.toString(map.get('a')));
//        System.out.println(map.get('b'));
        try{
            Console cons=System.console();
            String username=cons.readLine("User Name");
            char[] passwd=cons.readPassword("Password");
            System.out.println(username);
            System.out.println(Arrays.toString(passwd));
        }
        catch (NullPointerException e){
            System.out.println("it is null");
        }



    }
}
