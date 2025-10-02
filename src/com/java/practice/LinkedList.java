package com.java.practice;

//class Node01{
//    int data;
//    Node next;
//    public Node01(int data){
//        this.data=data;
//        this.next=null;
//    }
//    public Node01(int data,Node next){
//        this.data=data;
//        this.next=next;
//    }
//};
//public class LinkedList {
//    public static void main(String[] args) {
//        int[] arr = {2,4,3};
//        int[] arr1={5,6,4};
//        Node head1 = create_linked_list(arr);
//        Node head2=create_linked_list(arr1);
//        Node head=twoSum(head1,head2);
//        print(head);
        //System.out.println(head.data);
//        head=deleteHead(head);
//        System.out.println();
//        print(head);
//        head=deleteHead(head);
//        System.out.println();
//        print(head);
//        head=deleteTail(head);


//        head = deleteAtPosition(head, 1);
//
//        print(head);
//        System.out.println();
//        print_reverse(head);
//        System.out.println();
//        head = InsertAtHead(head, 1);
//        print(head);
//        head = inserAtTail(head, 5);
//        print(head);
//        head = inserAtTail(head, 10);
//        print(head);
//        head = insertAtPosition(head, 11, 5);
//        print(head);
//        head = inserAtTail(head, 100);
//        head = insertAtPosition(head, 22, 3);
//        print(head);
//    }
//    public static Node create_linked_list(int[] arr){
//        int len=arr.length;
//        if(len==0) return null;
//        Node head=new Node(arr[0]);
//        Node mover=head;
//        for(int i=1;i<len;i++){
//            Node temp=new Node(arr[i]);
//            mover.next=temp;
//            mover=temp;
//        }
//        return head;
//    }
//    public static void print(Node head){
//        System.out.println();
//        Node temp=head;
//        while(temp!=null){
//            System.out.print(temp.data+" ");
//            temp=temp.next;
//        }
//    }
//    public static Node deleteHead(Node head){
//        if(head==null) return head;
//        head=head.next;
//        return head;
//    }
//    public static Node deleteTail(Node head){
//        Node temp=head;
//        if(head==null || head.next==null){
//            return null;
//        }
//        while(temp.next.next!=null){
//            temp=temp.next;
//        }
//        temp.next=null;
//        return head;
//    }
//    public static Node deleteAtPosition(Node head,int k){
//        if(k==1) return deleteHead(head);
//        int cnt=0;
//        Node temp=head;
//        Node prev=null;
//        while(temp!=null){
//           cnt++;
//           if(cnt==k){
//               prev.next=temp.next;
//               temp.next=null;
//               break;
//           }
//           prev=temp;
//           temp=temp.next;
//        }
//        return head;
//    }
//    public static void print_reverse(Node head){
//        if(head==null) return;
//        print_reverse(head.next);
//        System.out.print(head.data+" ");
//    }
//    public static Node InsertAtHead(Node head,int data){
//        return new Node(data,head);
//    }
//    public static Node inserAtTail(Node head,int data){
//        Node temp=head;
//        if(head==null){
//            return new Node(data);
//        }
//        while(temp.next!=null){
//            temp=temp.next;
//        }
//        temp.next=new Node(data);
//        return head;
//    }
//    public static Node insertAtPosition(Node head,int data,int k){
//        if(k==1){
//            return InsertAtHead(head,data);
//        }
//        Node temp=head;
//        int cnt=0;
//        while(temp!=null){
//            ++cnt;
//            if(cnt==k-1){
//                Node temp1=new Node(data,temp.next);
//                temp.next=temp1;
//            }
//            temp=temp.next;
//        }
//        return head;
//    }
//    public static Node twoSum(Node head1,Node head2){
//        int n1=sum(head1,0);
//        int n2=sum(head2,0);
//        int result=n1+n2;
//        System.out.println(result);
//        Node head=null;
//        if(result!=0){
//            head=new Node(result%10);
//            result/=10;
//        }
//        Node temp=head;
//        while(result!=0){
//            System.out.println(result);
//            int data=result%10;
//            temp.next=new Node(data);
//            result/=10;
//        }
//        return head;
//    }
//    public static int sum(Node head,int reverse_number){
//        if(head==null){
//            return reverse_number;
//        }
//        else{
//            int digit=head.data;
//            reverse_number=(reverse_number*10)+digit;
//            return sum(head.next,reverse_number);
//        }
//    }
//}
