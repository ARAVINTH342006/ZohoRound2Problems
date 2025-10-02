package com.java.practice;

import java.lang.reflect.Array;
import java.util.Arrays;

abstract public class Pattern {
    public static void main(String[] args) {
        
    }
}

class Pattern1{
    static class Pattern2{

    }
    public static void pattern1(){
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        int array_length=arr.length;
        for (int i = 0; i < array_length; i++) {
            for (int j = 0; j < array_length; j++) {
                System.out.print(arr[i][j]+arr[(array_length-j)-1][(array_length-i)-1]);
            }
            System.out.println();
        }


    }
    public static void pattern2(int n){
        for (int i = 0; i < n; i++) {
            for (int j = (n*i)+1 ; j <= (n*(i+1)); j++) {
                System.out.printf("%3d",j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
         //pattern1();
         pattern2(5);
    }
}

class Outer {
    static class Inner {
        public static void main(String[] args) {
            System.out.println("hello");
        }
        class NextedInnner{
            public static void main(String[] args) {
                System.out.println("hi");
            }
            static void display(){
                System.out.println("nextedInnerclass");
            }
            void display1(){
                System.out.println("nextedinnerclass diplay1");
            }
        }
        static void display() {
            System.out.println("Inside non-static inner class");
        }
        void display1(){
            System.out.println("hello");
        }
    }
    class Inner1{
        static void display(){
            System.out.println("hi Inner1");
        }
    }

    public static void main(String[] args) {

        Inner obj=new Inner();
        obj.display1();
        Inner.NextedInnner.display();
        Inner.NextedInnner obj1=obj.new NextedInnner();
        obj1.display1();
        Outer.Inner1.display();
    }
}
