import javax.sound.midi.Soundbank;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class String_problems {
    public static void main(String[] args) {
//        String address = "1.1.1.1";
//
//        ip_Address(address);
//          String s = "codeleet";
//          int[] indices = {4,5,6,7,0,2,1,3};
//        Scanner scan=new Scanner(System.in);
//        String str=scan.next();
//        boolean[] b=new boolean[str.length()];
//        int[] n=new int[str.length()];
//        for(int i=0;i<str.length();i++){
//            if(!b[i]){
//                n[i]=1;
//                for(int j=i+1;j<str.length();j++){
//                    if(str.charAt(i)==str.charAt(j)){
//                        n[i]++;
//                        b[j]=true;
//                    }
//                }
//            }
//        }
//        int max=n[0];
//        int second=-1;
//        for(int i=0;i<n.length;i++){
//            if(max<n[i]){
//                second=max;
//                max=n[i];
//            }
//            else if(second<n[i] && max!=second){
//                second=n[i];
//            }
//        }
//        for(int i=0;i<n.length;i++){
//            if(second==n[i]){
//                System.out.print(str.charAt(i));
//                break;
//            }
//        }
        int[] arr1={9,2,3,1,4,6,9,10,12,32};
        int[] arr2={2,3,9,6,4,1,44};
        //subArray(arr1,arr2);
        subArrayUnOrder(arr1,arr2);
    }

    public static void  ip_Address(String address){
        StringBuilder build = new StringBuilder();
        for (int i :address.toCharArray()){
            if(i=='.') build.append("[.]");
            else build.append((char)i);
        }
        System.out.println(build);

    }
    public static void restoreString(String s, int[] indices) {
       char[] c=new char[s.length()];
       int j=0;
       for (int i:s.toCharArray()) c[indices[j++]]=(char)i;
       System.out.println(c);
    }
    public static void count_Of_Last(String s){
        int count=0;
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)==' ' || i==0){
                break;
            }
            else count++;
        }
        System.out.print(count);

    }
    public static void subArray(int[] arr1,int[] arr2){
        int i=0;
        int j=0;
        while(j<arr2.length && i<arr1.length){
            if(arr1[i]==arr2[j]) j++;
            i++;
        }
        System.out.println(j==arr2.length);
    }
    public static void subArrayUnOrder(int[] arr1,int[] arr2){
        Set<Integer> s=new HashSet<>();
        if(arr1.length < arr2.length){
            System.out.println(false);
            return;
        }
        for (int i : arr1) s.add(i);
        for(int i : arr2) {
            if(!s.contains(i)){
                System.out.println(false);
                return;
            }
        }
        System.out.println(true);
    }
}
