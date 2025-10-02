package com.java.Learning;

import java.util.*;
import java.util.stream.Collectors;

public class Collections1 {
    public static void main(String[] args) {
        int[] a1={1,2,3};
        Integer[] b1={8,9,1,2,0,3,6,7,90};
        Arrays.sort(b1,(a,b)->b-a);
        System.out.println(Arrays.toString(b1));
        //System.out.println(Arrays.equals(a1,b1));
        int[] s=new int[20];
        Arrays.fill(s,0,10,1);
        try{
            Arrays.fill(s,10,25,2);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Give the correct index");
        }
        System.out.println(Arrays.toString(s));

        List<Student> list = Arrays.asList(
                new Student("Arun", 22, 87.5),
                new Student("Bala", 21, 92.0),
                new Student("Chitra", 22, 87.5),
                new Student("Deepa", 22, 95.0),
                new Student("Esha", 21, 92.0)
        );
        Collections.sort(list,Comparator.comparing((Student s1) -> s1.age)
                .thenComparing(Comparator.comparing((Student s2)->s2.marks).reversed()
                ));
                System.out.println(list);
    }
}
class Student {
    String name;
    int age;
    double marks;

    Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " - " + age + " - " + marks;
    }
}
