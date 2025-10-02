package com.java;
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
public class LinkedList {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        Node head=createList(arr);
        print(head);
        int n=4;
        head=removeFromLast(head,n);
        print(head);
    }
    public static Node createList(int[] arr){
        Node head=null;
        if(head==null){
            head=new Node(arr[0]);
        }
        Node prev=head;
        for(int i=1;i<arr.length;++i){
            Node temp=new Node(arr[i]);
            prev.next=temp;
            prev=temp;
        }

        return head;
    }
    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
    public static Node removeFromLast(Node head,int n){
        Node fast=head;
        Node slow=head;

        for(int i=0;i<n;++i){
            fast=fast.next;
        }

        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return head;
    }
}
