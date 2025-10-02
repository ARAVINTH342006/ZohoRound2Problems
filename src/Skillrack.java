import javax.sound.midi.Soundbank;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Skillrack {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();

        int[] arr=new int[n];
        for(int i=0;i<n;++i){
            arr[i]=scan.nextInt();
        }
        int count=0;
        while(true){
            int min=fun(Integer.MAX_VALUE,arr);
            if(min==Integer.MAX_VALUE){
                System.out.println(count);
                break;
            }
            for(int i=0;i<arr.length;++i){
                if(arr[i]!=0){
                    arr[i]-=min;
                }
            }
            count++;
        }
    }
    public static int fun(int min,int[] arr){
        for(int i=0;i<arr.length;++i){
            if(arr[i]!=0){
                min=Math.min(min,arr[i]);
            }
        }
        return min;
    }
}
class PrefixString{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String str=scan.next();

        int n=scan.nextInt();

        String[] strings=new String[n];

        for(int i=0;i<n;++i){
            strings[i]=scan.next();
        }

        int i=0;
        int j=0;
        while(i<str.length()){
            int len=strings[j].length();
            if(i+len<str.length() && !str.substring(i,i+len).equals(strings[j])){
                System.out.println(str.substring(i,len));
                System.out.println(false);
                return;
            }
            i+=len;
            j++;
        }
        System.out.println(true);
    }
}
class LeetCode{
    public static void main(String[] args) {
        List<Integer> bulbs=new ArrayList<>();
        int n=3;
        for(int i=0;i<n;++i){
            bulbs.add(0);
        }

        for(int i=1;i<=n;++i){
            if(i==1){
                bulbs.replaceAll(j->j+1);
            }
            else if(i==2){
                for(int j=1;j<=n;++j){
                    if(j%2==0){
                        bulbs.set(j-1,0);
                    }
                }
            }
            else if(i==n){
                if(bulbs.get(i-1)==0){
                    bulbs.set(i-1,1);
                }
                else{
                    bulbs.set(i-1,0);
                }
            }
            else{
                for(int j=1;j<=n;++j){
                    if(j%i==0){
                        if(bulbs.get(j-1)==0){
                            bulbs.set(j-1,1);
                        }
                        else{
                            bulbs.set(j-1,0);
                        }
                    }
                }
            }
        }

        int count=0;

        for(int i=0;i<bulbs.size();++i){
            if(bulbs.get(i)==1){
                count++;
            }
        }

        System.out.println(count);
    }
}
class NextGreater{
    public static void main(String[] args) {
        int n=12;
        int len=(int)Math.log10(n)+1;
        String original=String.valueOf(n);

        int[] count=new int[10];
        for(int i=0;i<len;++i){
            count[original.charAt(i)-'0']++;
        }

        StringBuilder org=new StringBuilder();

        for(int i=0;i<9;++i) org.append(count[i]);


        for(int i=n+1;i<Math.pow(10,len);++i){
            String o=String.valueOf(i);
            int[] count1=new int[10];
            for(int j=0;j<len;j++){
                count1[o.charAt(j)-'0']++;
            }

            StringBuilder str=new StringBuilder();
            for(int j=0;j<9;++j) str.append(count1[j]);
            if(str.toString().equals(org)){
                System.out.println(Integer.parseInt(str.toString()));
                return;
            }
        }
        System.out.println(-1);
    }
}