package com.java.practice;

import java.util.*;

public class GenericPart1 {
    public static void main(String[] args) {
//        List lst=new ArrayList();
//        lst.add(5);
//        lst.add("hello");
//        try {
//            String a=(String) lst.get(0);
//            System.out.println(a);
//        }
//        catch (ClassCastException e){
//            System.out.println("it is not string");
//        }
//
//        String str=(String)lst.get(1);
//        System.out.println(str);
//        Object obj = new ArrayList<>();
//        if (obj instanceof List) {
//            System.out.println("This is a List of Strings");
//       }
//        String myString = "java";
//        String indentedString = myString.indent(5);
//        System.out.println(indentedString);
        class Box<T> { // T is a type parameter
            T[] t;
            //t=new T[];
            private T value;
            public void set(T value) {
                this.value = value;
            }
            public T get() {
                return value;
            }
        }
        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        System.out.println(intBox.get());
        Box<String> str=new Box<>();
        str.set("hello");
        System.out.println(str.get());
    }
}


