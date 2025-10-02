import java.util.Scanner;
import java.lang.Math;

public class Normal_problem {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
//        int start= scan.nextInt();
//        int end=scan.nextInt();
//        System.out.println((start+(end-start)/2)+1);
       // prime_NumbersBetween_Range(start,end);
        int a=reverseRecursive(1234);
        int b=78;
//        random_Program(a,b);
        //System.out.println(reverseRecursive(a));
        atomorphic(10);
        int start=20;
        int end=100;
        fibonacci_range(start,end);
//        for (int i = start; i <=end ; i++) {
//            if(check(i)){
//                System.out.println(i);
//            }
//        }
    }
    public static void random_Program(int a,int b){
        int c=reverse(a);
        System.out.println((c==a) ? c-b : c+b);
    }
    public static int reverse(int n){
        int sum=0;
        while(n!=0){
            sum=(sum * 10)+ n % 10;
            n/=10;
        }
        return sum;
    }
    public static boolean prime(int n){
        for (int i = 2; i <n/2 ; i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
    public static void prime_NumbersBetween_Range(int start,int end){

        boolean[] b=new boolean[end-start+1];
        start = (start % 2 == 0) ? start : ++start ;
        for (int i = start; i <= end; i++) b[i-start]=prime(i);
        for(int i=start; i<= end; i++ ) if(b[i-start]) System.out.printf("%d ",i);

    }
    public static int reverseRecursive(int n) {
        int sign = n < 0 ? -1 : 1;
        return sign * helper(Math.abs(n), 0);
    }

    private static int helper(int n, int rev) {
        if (n == 0) {
            return rev;
        }
        return helper(n / 10, rev * 10 + n % 10);
    }
    public static void atomorphic(int n){
        int digit=(int)Math.log10(n)+1;
        int pow_digit=(int)Math.pow(10,digit);
        System.out.println((n == (n*n) % pow_digit) ? "atomorphic" : "Not atomorphic");
    }
    public static boolean check(int n){
        double a=Math.sqrt(n);
        return Math.floor(a)==Math.ceil(a);
    }

    public static int reverse_half(int n){
        int digit=(int)Math.log10(n)+1;
        if(digit==1) return n;
        int half = (digit % 2==0) ? digit/2 : (digit/2)+1;
        int i=digit;
        int sum=0;
        while(i>0){
            i--;
            sum*=10+(n%10);
            n/=10;
        }
        return n*(int)Math.pow(10,half)+sum;
    }
    public static void fibonacci_range(int start,int end){
        int a=0;
        int b=1;
        while(a<start){
            b=a+b;
            a=b-a;
        }
        while(a<=end ){
            System.out.println(a);
            b=a+b;
            a=b-a;
        }
    }
}
