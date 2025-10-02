import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Syntax {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
       //problem 1
        //constant_Vowel(scan.next());

        //problem 2
        //problem2(scan.nextInt(),scan);

        //problem 3
        //panagaram_Check(scan.nextLine());

        //problem 4
        //binarysearch(scan.nextInt(),scan);

        //perfect number
        //perfect_Number(scan.nextInt());

        //problem 9
        //decimal_to_Binary(scan.nextInt());

        //print duplicate
        //print_Duplicate(scan.nextInt(),scan);

        //reverse first and second half
        //reverse(scan.nextInt(),scan);

        //problem 6
        //print1(scan.nextLine());

        //problem 13
        arrays_based(scan.nextInt(), scan.nextInt(), scan);
    }
    public static void constant_Vowel(String s){
        for(int i=0;i<s.length();i++){
            int store=s.charAt(i);
            if(store=='a' || store=='A' || store=='e' || store=='E' || store=='i' || store=='I' || store=='o' || store=='O' || store=='u' || store=='U'){
                System.out.print("@");
            }
            else{
                System.out.print("$");
            }
        }
    }
    public static void problem2(int n,Scanner scan){
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=scan.nextInt();
        }
        Arrays.sort(arr);
        int i;
        int j;
        for(i=0,j=n-1;i<j;i++,j--){
            System.out.print(arr[i]+" ");
            System.out.print(arr[j]+" ");
        }
        if((n/2)!=0){
            System.out.print(arr[i]);
        }
    }
    public static void panagaram_Check(String s){
        boolean[] b=new boolean[26];
        for(int i=0;i<s.length();i++){
            char store=s.charAt(i);
            if(store!=' '){
                b[s.charAt(i)-97]=true;
            }
        }
        for(boolean b1:b){
            if(!b1){
                System.out.println("Not panagram");
                return;
            }
        }
        System.out.println("Panagram");
    }
    public static void binarysearch(int n,Scanner scan){
        int[] arr=new int[n];
        System.out.println("elements");
        for (int i = 0; i < n; i++) {
            arr[i]= scan.nextInt();
        }
        System.out.println("Key");
        int key= scan.nextInt();
        System.out.println("position");
        int store=Arrays.binarySearch(arr,key);
        System.out.println(store);
    }
    public static void perfect_Number(int n){
        int sum=0;
        int duplicate=n;
        while(n!=0){
           sum=sum+fact(n%10);
           n/=10;
        }
        System.out.println(duplicate==sum ? "perfect number" : "not perfect number");
    }
    public static int fact(int n){
        if(n==0 || n==1) return 1;
        return n*fact(n-1);
    }
    public static void decimal_to_Binary(int n){
        int i=0;
        int sum=0;
        while(n!=0){
            sum=sum+(int)Math.pow(10,i)*(n%2);
            n/=2;
            i++;
        }
        System.out.println(sum);
    }
    public static void print_Duplicate(int n,Scanner scan){
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=scan.nextInt();
        }
        Set<Integer> s=new HashSet<>();
        for(int i:arr){
            s.add(i);
        }
        System.out.println(s);
    }
    public static void reverse(int n,Scanner scan){
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= scan.nextInt();
        }
        int n1=n/2;
        reverse1(arr,0,n1);
        reverse1(arr,n1+1,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void reverse1(int[] arr,int s,int e){
        for(int i=s,j=e;i<j;i++,j--){
            arr[i]=arr[j]+arr[i]-(arr[j]=arr[i]);
        }
    }
    public static void print1(String s){
        int sum1=0;
        String[] s1=s.split(" ");
        int max=Integer.MIN_VALUE;
        String store="";
        for (String s2:s1){
            int len=s2.length();
            if(max<len){
                store=s2;
            }
        }
        for(char i:store.toCharArray()){
            sum1=sum1+(int)i;
        }
        System.out.println(sum1);
    }
    public static void arrays_based(int n,int m,Scanner scan){
        int[][] arr=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]= scan.nextInt();
            }
        }
        int max=Integer.MIN_VALUE;
        int sum=0;
        for (int i = 0; i < n; i++) {
            sum=0;
            for (int j = i,k=0; j>=0 ;j--,k++) {
                sum=sum+arr[j][k];
            }
            max=Math.max(sum,max);
        }
        for(int i=1;i<n;i++){
            sum=0;
            for (int j = n-1, k=i; j >=(i-1); j--,k++) {
                sum=sum+arr[j][k];
            }
            max=Math.max(sum,max);
        }
        System.out.println(max);
    }
}