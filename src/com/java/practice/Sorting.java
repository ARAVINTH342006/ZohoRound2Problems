package com.java.practice;

import javax.sound.midi.Soundbank;
import java.util.*;

public class Sorting {
    public static void main(String[] args) {
        int[][] arr={{1,1,2,2,3,4},{1,1,1,2},{1,1,1,5},{2,4},{5,7},{6,9}};
        Arrays.sort(arr,(a,b)->{
            if(a[0]!=b[0]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[1],b[1]);
        });
        System.out.println(Arrays.deepToString(arr));

        Arrays.sort(arr,(a,b)->{
            int len=Math.min(a.length,b.length);
            for (int i = 0; i < len; i++) {
                if(a[i]!=b[i]) return Integer.compare(a[i],b[i]);
            }
            return Integer.compare(a.length,b.length);
        });
        System.out.println(Arrays.deepToString(arr));
        Arrays.sort(arr,(a,b)->{
            int len=Math.min(a.length,b.length);
            for (int i = 0; i < len; i++) {
                if(a[i]!=b[i]) return Integer.compare(b[i],a[i]);
            }
            return Integer.compare(b.length,a.length);
        });
        System.out.println(Arrays.deepToString(arr));

        String[][] data = {
                {"apple", "banana"},
                {"apple", "bat"},
                {"apple"},
                {"apple", "banana", "zebra"},
                {"ant"}
        };
        Arrays.sort(data,(a,b)->{
            int len=Math.min(a.length,b.length);
            for (int i = 0; i < len; i++) {
                int cmp=a[i].compareTo(b[i]);
                if(cmp!=0) return cmp;
            }
            return Integer.compare(a.length,b.length);
        });
        System.out.println(Arrays.deepToString(data));
    }
}
