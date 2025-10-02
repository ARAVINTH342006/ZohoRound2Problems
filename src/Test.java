import javax.sound.midi.Soundbank;
import java.util.Arrays;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
         String s="program";
         pattern20(s);
//        Scanner scan=new Scanner(System.in);

     //reverse_String();
        //age eligible or not
//        int number=scan.nextInt();
//        System.out.println((number>=18) ? "Eligible for vote" : "Not Eligible");

        //kth minimum
//        int n=scan.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]= scan.nextInt();
//        }
//        int k= scan.nextInt();
//        Arrays.sort(arr);
//        System.out.println(arr[k-1]);

//        //longest String
//        String[] str=scan.nextLine().strip().split(" ");
//        int max=str[0].length();
//        String store=str[0];
//        for(String s:str){
//            int len=s.length();
//            if(max<len){
//                store=s;
//            }
//        }
//        System.out.println(store);
//
        //Number palindrome
//        int n1=scan.nextInt();
//        int n2=scan.nextInt();
//        int sum=0;
//        while(n1!=0){
//            sum=sum*10+(n1%10);
//            n1/=10;
//        }
//        System.out.println(n2==sum ? "Palindrome" : "Not palindrome");
//
//        //a12bb35   ---- o/p 5321
//        String str1=scan.next();
//        for(int i=str1.length()-1 ; i>=0;i--){
//            char s1=str1.charAt(i);
//            if(s1>='0' && s1<='9'){
//                System.out.print(s1);
//            }
//        }
//
        //you=75
        //confused-003
//        String s=scan.next();
//        int sum=0;
//        for(int i=0;i<s.length();i++){
//            int store=(int)s.charAt(i);
//            if(i%2==1){
//                sum+=store;
//            }
////            else {
////                sum +=store;
////            }
//        }
//        String result="";
//        while(sum!=0){
//           result+=sum%10;
//           sum/=10;
//       }
       // System.out.println(result);
//        System.out.println(164-89);
    }
    public static void reverse_String(){
        String s="a good   example";
        String[] str=s.strip().split(" ");

        System.out.print(Arrays.toString(str));

        String s2="";

        for(int i=str.length-1;i>=0;i--){
            if((str[i]!="")){
                s2=s2+str[i].strip();
                if(i==0){
                    break;
                }
                else{
                    s2=s2+" ";
                }
            }

        }
        System.out.println(s2);
    }
    public static void pattern20(String s){
        int len=s.length();
        for(int i=0;i<len;i++){
            int k=len/2;
            System.out.print(" ".repeat(len-1-i));
            for (int j = 0; j <=i; j++) {
                System.out.print(s.charAt((k++)%len)+" ");
            }
            System.out.println();
        }
    }
}
