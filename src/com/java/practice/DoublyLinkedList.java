package com.java.practice;

class Node1{
   Node1 prev;
   int data;
   Node1 next;
   public Node1(int data){
       this.prev=null;
       this.data=data;
       this.next=null;
   }
   public Node1(Node1 prev,int data){
       this.prev=prev;
       this.data=data;
       this.next=null;
   }
   public Node1(Node1 prev,int data,Node1 next){
       this.prev=prev;
       this.data=data;
       this.next=next;
   }
}
public class DoublyLinkedList {
    public static void main(String[] args) {
       int[] arr={};
       Node1 head=doublylinkedlist(arr);
       print(head);
       head=deleteAtPosition(head,3);
       print(head);
       head=insertAthead(head,5);
       print(head);
       head=insertAthead(head,10);
       print(head);
       head=insertAtTail(head,11);
       print(head);
       head=insertAtTail(head,12);
       print(head);
       head=insertAthead(head,1);
       print(head);
       head=insertAtPosition(head,100,1);
       print(head);
    }
    public static Node1 insertAtPosition(Node1 head,int data,int k){
        if(head==null){
            return new Node1(data);
        }
        if(k==1){
            return insertAthead(head,data);
        }
        int cnt=0;
        Node1 temp=head;
        while (temp!=null){
            ++cnt;
            if(cnt==k-1){
                break;
            }
            temp=temp.next;
        }
        if(temp==null){
            return head;
        }
        Node1 temp1=new Node1(temp,data,temp.next);
        if(temp.next!=null) {
            temp.next.prev = temp1;
        }
        temp.next=temp1;
        return head;
    }
    public static Node1 doublylinkedlist(int[] arr){
        if(arr.length==0) return null;
        Node1 head=new Node1(arr[0]);
        Node1 prev=head;
        for(int i=1;i<arr.length;i++){
            Node1 temp=new Node1(prev,arr[i]);
            prev.next=temp;
            prev=temp;
        }
        return head;
    }
    public static void print(Node1 head){
        System.out.println();
        Node1 temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static Node1 deleteHeadDll(Node1 head){
        if(head==null || head.next==null){
            return null;
        }
        Node1 temp=head;
        head=head.next;
        temp.next=null;
        head.prev=null;
        return head;
    }
    public static Node1 deleteTail(Node1 head){

        if(head==null || head.next==null) {
            return null;
        }
        Node1 temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.prev.next=null;
        temp.prev=null;
        return head;
    }
    public static Node1 deleteAtPosition(Node1 head,int k){
        if(head==null){
            return null;
        }
        if(k==1){
            return deleteHeadDll(head);
        }
        Node1 temp=head;
        int cnt=0;
        while(temp!=null){
            ++cnt;
            if(cnt==k){
                break;
            }
            temp=temp.next;
        }
        if(temp==null) return head;

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }

        temp.prev=null;
        temp.next=null;
        return head;
    }
    public static Node1 insertAthead(Node1 head,int data){
        Node1 temp=new Node1(data);
        if(head==null){
            head=temp;
            return head;
        }
        head.prev=temp;
        temp.next=head;
        head=temp;
        return head;
    }
    public static Node1 insertAtTail(Node1 head,int data){
        if(head==null){
            return new Node1(data);
        }
        Node1 temp1=head;
        while(temp1.next!=null){
            temp1=temp1.next;
        }
        Node1 temp=new Node1(data);
        temp.prev=temp1;
        temp1.next=temp;
        return head;
    }
}
