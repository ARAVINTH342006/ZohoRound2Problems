package Mathematics;
import java.util.*;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.TreeVisitor;

import java.util.*;

public class Problem1 {
    public static void main(String[] str){

        //euclidean();
        //junggler();
        //snail();
       //subsequence();
        //sumOfSequence();
        //sum_of_series();
        //tow_Polynomial();
        //nextGreaterElement();
      //  System.out.println(monkey(5));
        char a='a';
        char b='5';
        a= (char)((a ^ b) ^ (b=a));
        System.out.println( a+ " "+b);
       // subsequence1();
       int[] arr={0 ,-1 ,2 ,-3 ,1};
        //System.out.println(twoSum(arr,-2));
//        int max=arr[0];
//        for(int i=1;i< arr.length;i++){
//            if(max<arr[i]){
//                max=arr[i];
//            }
//        }
//        int prod=1;
//        int i=2;
//        while(i<=max){
//            boolean accept=false;
//            for(int j=0;j < arr.length;j++){
//                if(arr[j]%i==0){
//                    arr[j]/=i;
//                    accept=true;
//                }
//            }
//            if(accept){
//                prod*=i;
//            }
//            else{
//                i++;
//            }
//        }
//        System.out.println(prod);
    }
    public static void euclidean(){
        int a=60;
        int b=36;
        int min=a>b ? b : a;
        int i=2;
        int result=1;
        while(i<=min){
            boolean value=false;
            if(a%i==0 && b%i==0){
                a/=i;
                b/=i;
                result*=i;
                value=true;
            }
            if(!value){
                i++;
            }
        }
        System.out.println(result);
    }
    public static void junggler(){
        int n=3;
        int prev=n;
        System.out.print(prev+" ");

        while(prev!=1){
            if((prev & 1) == 1){
                prev=(int)Math.pow(prev,1.5);
            }
            else{
                prev=(int)Math.pow(prev,0.5);
            }
            System.out.print(prev+" ");
        }
    }
    public static void snail(){
        int n=30;
        int count=0;

        int feet_up=3;
        int feet_down=2;

        int step=0;
        while(true){
            step+=feet_up;
            count++;
            if(step==n){
                break;
            }
            step-=feet_down;
        }
        System.out.print(count);
    }
    static boolean twoSum(int arr[], int target) {
        // code here
        Set<Integer> s=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            int s1=target-arr[i];
            if(s.contains(s1)){
                return true;
            }
            s.add(arr[i]);

        }
        System.out.println(s);
        return false;
    }
    public static void subsequence(){
        String str="abc";

        int len=str.length();

        int sbsequence=(1<<len);

        List<List<Character>> ans=new ArrayList<>();

        for(int i=0;i<sbsequence;i++){
            List<Character> arr=new ArrayList<>();
            for (int j = 0; j < len; j++) {
                if((i & (1<<j))!=0){
                    arr.add(str.charAt(j));
                }
            }
            ans.add(arr);
        }
        System.out.println(ans);
    }
    public static void sumOfSequence(){
        int n=5;

        int prev=2;
        System.out.print(prev+" ");

        int m=10;

        for(int i=1;i<n;i++){
            prev=(2*m+prev);
            System.out.print(prev+" ");
            m*=10;
        }
    }
    public static void sum_of_series(){
        double a=(double)7/100;
        int n=2;
        double total=0;
        double mul=10;
        for(int i=0;i<n+1;i++){
            total=total+6/mul;
            mul*=10;
        }
        System.out.printf("%."+(n+1)+"f",total);
    }
    public static void tow_Polynomial(){
        int[] n1={5,0,10,6};
        int[] n2={1,2,4};

        int len1=n1.length;
        int len2=n2.length;

        int[] arr=new int[Math.min(len1,len2)*2];

        for(int i=0;i<len1;i++){
            for(int j=0;j<len2;j++){
                arr[i+j]+=n1[i]*n2[j];
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void nextGreaterElement(){
        int n=218;
        int[] m=freq(n);
        int len=count(n);

        for (int i = n+1; i <=Math.pow(10,len); i++) {
            int[] s=freq(i);
            if(check(m,s)){
                System.out.println(i);
                return;
            }
        }
        System.out.println(-1);

    }
    public static boolean check(int[] n1,int[] n2){
        for(int i=0;i<10;i++){
            if(n1[i]!=n2[i]){
                return false;
            }
        }
        return true;
    }
    public static int[] freq(int n){
        int[] arr=new int[10];
        while(n!=0){
            arr[n%10]++;
            n/=10;
        }
        return arr;
    }
    public static int count(int n){
        int result=0;
        while(n!=0){
            n/=10;
            result++;
        }
        return result;
    }
    public static int monkey(int n){
        if(n<0){
            return 0;
        }
        if(n==0) return 1;
        return monkey(n-1)+monkey(n-2)+monkey(n-3);
    }
//    public static void traversal(Node temp){
//        if()
//    }
    public static void subsequence1(){
        int[] arr={3,1,2};
        List<List<Integer>> lst=new ArrayList<>();
        List<Integer> lst1=new ArrayList<>();
        fun(0,arr,lst1,lst,arr.length);
        System.out.println(lst);
    }
    public static void fun(int i,int[] arr,List<Integer> lst1,List<List<Integer>> lst,int n){
        if(i>=n){
            lst.add(new ArrayList<>(lst1));
            return;
        }
        lst1.add(arr[i]);
        fun(i+1,arr,lst1,lst,n);
        lst1.remove(lst1.size()-1);
        fun(i+1,arr,lst1,lst,n);
    }
}


class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

class BinaryTree1{
    Node root;

    // Inorder Traversal: Left → Root → Right
    void inorder() {
        inorder(root);
    }

    void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    // Preorder Traversal: Root → Left → Right
    void preorder() {
        preorder(root);
    }

    void preorder(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // Postorder Traversal: Left → Right → Root
    void postorder() {
        postorder(root);
    }

    void postorder(Node node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    // Level Order Traversal: Top-down, left to right
    void levelOrder() {
        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            System.out.print(temp.data + " ");

            if (temp.left != null) queue.add(temp.left);
            if (temp.right != null) queue.add(temp.right);
        }
    }
}

class TreeTraversalDemo {
    public static void main(String[] args) {
        BinaryTree1 tree = new BinaryTree1();

        // Tree structure:
        //        1
        //       / \
        //      2   3
        //     / \
        //    4   5

        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.print("Inorder Traversal: ");
        tree.inorder();      // Output: 4 2 5 1 3

        System.out.print("\nPreorder Traversal: ");
        tree.preorder();     // Output: 1 2 4 5 3

        System.out.print("\nPostorder Traversal: ");
        tree.postorder();    // Output: 4 5 2 3 1

        System.out.print("\nLevel Order Traversal: ");
        tree.levelOrder();   // Output: 1
        //
    }
}