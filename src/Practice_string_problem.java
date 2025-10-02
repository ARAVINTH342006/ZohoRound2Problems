import java.util.ArrayList;
import java.util.Scanner;

public class Practice_string_problem {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String[] str=scan.nextLine().split(" ");
        for(String s: str) System.out.println(s);
        int max=0;
        String store="";
        ArrayList arr=new ArrayList();
        for(int i=0 ; i < str.length ; i++){
            int len=str[i].length();
            if(max<len){
                max=len;
                arr.add(str[i]);
            }
        }
        System.out.println(arr);
    }
}
