package com.java.practice;

import java.util.Arrays;

public class StackANDQueue {
    static int top=-1;
    static int[] st=new int[10];
    private static void push(int ele){
        if(top==9){
            System.out.println("stack is full");
            return;
        }
        st[++top]=ele;
    }
    private static void pop(){
        if(top==-1) return;
        int pop_element=st[top--];
        System.out.println(pop_element);
        return;
    }

    private static void top(){
        if(top==-1){
            System.out.println("Empty stack");
            --top;
            return;
        }
        System.out.println(st[top]);
    }
    private static void size(){
        System.out.println(top+1);
    }
    private static void show(){
        for(int i=0;i<=top;++i){
            System.out.print(st[i]+" ");
        }
    }
    public static void main(String[] args) {
        push(6);
        push(5);
        System.out.println(Arrays.toString(st));
        pop();
        push(11);
        System.out.println(Arrays.toString(st));
        push(12);
        System.out.println(Arrays.toString(st));
        push(0);
        System.out.println(Arrays.toString(st));
        push(1);
        System.out.println(Arrays.toString(st));
        push(11);
        push(6);
        System.out.println(Arrays.toString(st));
        push(7);
        System.out.println(Arrays.toString(st));
        push(9);
        System.out.println(Arrays.toString(st));
        push(3);
        System.out.println(Arrays.toString(st));
        pop();
        System.out.println(Arrays.toString(st));
        pop();
        System.out.println(Arrays.toString(st));
        show();
    }
}
class QueueArray{
    static int[] qu=new int[10];
    static int start=-1;
    static int end=-1;
    static int currSize=0;

    private static void push(int ele){
        if(currSize==10){
            System.out.println("queue is full");
            return;
        }
        else if(currSize==0){
            start=0;
            end=0;
        }
        else{
            end=(end+1)%10;
        }
        qu[end]=ele;
        currSize+=1;
    }
    private static void pop(){
        if(currSize==0){
            System.out.println("queue is empty");
            return;
        } else if (currSize==1) {
            start=-1;
            end=-1;
        }
        else {
            int pop_element=qu[start];
            System.out.println(pop_element);
            start=(start+1)%10;
        }
        currSize-=1;
    }
    private static void size(){
        System.out.println(currSize);
    }
    public static void main(String[] args) {
        push(5);
        System.out.println(Arrays.toString(qu));
        push(10);
        System.out.println(Arrays.toString(qu));
        push(11);
        push(12);
        push(13);
        push(0);
        System.out.println(Arrays.toString(qu));
        push(1);
        System.out.println(Arrays.toString(qu));
        push(11);
        push(6);
        System.out.println(Arrays.toString(qu));
        push(12);
        push(12);
        System.out.println(Arrays.toString(qu));
        pop();
        pop();
        System.out.println(Arrays.toString(qu));
    }
}
class Node{
    int val;
    Node next;
    public Node(int val){
        this.val=val;
        this.next=null;
    }
    public Node(int val,Node next){
        this.val=val;
        this.next=next;
    }
}
class StackLL{
    static Node top=null;
    private static void push(int val){
        Node temp=new Node(val,top);
        top=temp;
    }
    private static void pop(){
        top=top.next;
    }
    private static void show(){
        System.out.println();
        Node temp=top;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        push(10);
        show();
        push(11);
        show();
        pop();
        show();
    }
}
class QueueLL{
    static Node start=null;
    static Node end=null;
    private static void push(int ele){
        Node temp=new Node(ele);
        if(start==null && end==null){
            end=temp;
            start=temp;
        }
        else{
            end.next=temp;
            end=temp;
        }
    }
    private static void pop(){
        if (start!=null) {
            start = start.next;
        }
        else {
            start=null;
            end=null;
        }
    }
    private static void print(){
        System.out.println();
        Node temp=start;
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        push(5);
        print();
        push(11);
        print();
        pop();
        print();
        pop();
        print();
        pop();
        print();
        push(10);
        print();
    }
}
