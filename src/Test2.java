import java.util.Arrays;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        //Evil number
//        int n=scan.nextInt();
//        int sum=0;
//        int i=0;
//        while(n!=0){
//            sum=sum+(int)Math.pow(10,i)*(n%2);
//            n/=2;
//            i++;
//        }
//        int result=0;
//        while(sum!=0){
//            result=result+(sum%10);
//            sum/=10;
//        }
//        System.out.println(result%2==0 ? "Not Evil Number" : "Evil number");

        //n natural numbers
//        int n1=scan.nextInt();
//        int store=n1*(n1+1)/2;
//        int sum=0;
//        while(store!=0){
//            sum=sum*10+store%10;
//            store/=10;
//        }
//        System.out.println(sum);


        //Railway Time
//        String str= scan.next();
//        int first=(int)str.charAt(0)-48;
//        int second=(int)str.charAt(1)-48;
//        int third=first*10+second;
//        if(str.charAt(8)=='P' || str.charAt(8)=='p'){
//            if(third==12){
//                System.out.print(12);
//            }
//            else{
//                third=third+12;
//                System.out.print(third);
//            }
//            for (int i = 2; i < 8; i++) {
//                System.out.print(str.charAt(i));
//            }
//        }
//        else{
//            if(third==12){
//                System.out.print("00");
//            }
//            else{
//                System.out.println(third);
//            }
//            for (int i = 2; i < 8; i++) {
//                System.out.print(str.charAt(i));
//            }
//        }


        //hashing method
        int n= scan.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]= scan.nextInt();
        }
        Arrays.sort(arr);
        boolean[] b=new boolean[arr[n-1]+1];
        System.out.println(b.length);
        for(int i:arr){
            b[i]=true;
        }
        for(int i=0;i<b.length;i++){
            if(b[i]){
                System.out.print(i+" ");
            }
        }

        //pattern
//        int n=scan.nextInt();
//        for(int i=1;i<=n;i++){
//            int sum=i;
//            for(int j=n-1;j>=(n-i);j--){
//                System.out.print(sum+" ");
//                sum=sum+(j%n);
//            }
//            System.out.println();
//        }

        //fibonassi
//        int n=scan.nextInt();
//        int first=0;
//        int second=1;
//        if(n==0){
//            System.out.println(first);
//            return;
//        }
//        if(n==1 || n==2){
//            System.out.println(second);
//            return;
//        }
//        int i=1;
//        while(i<=n){
//            int temp=second;
//            second=first+second;
//            first=temp;
//            i++;
//        }
//        System.out.println(second-1);
    }
}
