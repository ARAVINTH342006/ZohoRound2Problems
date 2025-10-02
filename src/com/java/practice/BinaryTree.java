package com.java.practice;

import java.util.List;

class ListNode{
    int data;
    ListNode left;
    ListNode right;
    public ListNode(int data){
        this.left=null;
        this.data=data;
        this.right=null;
    }
}
public class BinaryTree {
    public static void main(String[] args) {
        ListNode root=new ListNode(1);
        root.left=new ListNode(2);
        root.right=new ListNode(3);
        root.left.left=new ListNode(4);
        root.left.right=new ListNode(5);
        root.right.right=new ListNode(6);
        inorder_traversal(root);
        System.out.println();
        preorder_traversal(root);
        System.out.println();
        postorder_traversal(root);
    }
    public static void inorder_traversal(ListNode root){
        if(root==null) return;
        inorder_traversal(root.left);
        System.out.print(root.data+" ");
        inorder_traversal(root.right);
    }
    public static void preorder_traversal(ListNode root){
        if(root==null) return;
        System.out.print(root.data+" ");
        preorder_traversal(root.left);
        preorder_traversal(root.right);
    }
    public static void postorder_traversal(ListNode root){
        if(root==null) return;
        postorder_traversal(root.left);
        postorder_traversal(root.right);
        System.out.print(root.data+" ");
    }
}
