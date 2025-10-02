import java.util.*;

public class String_Problem {
    public static void main(String[] args){
       String str="i!     love: zoho 342006 hi";
      // string1(str);
       //String2(str);
       String s="racecar";
       String s1="rajan";
       //pattern2(s1);
      pattern1(s);
//        //System.out.println(sum_of_digit(19));
//        //output("a1b10");
//        string_5("BBaaaDcc");
//       String s="YZBCA";
//       for(int i=0;i<s.length();i++){
//            int ch=(s.charAt(i)-65);
//            System.out.print((char)((ch+2)%26+65));
//        }
//        Scanner scan=new Scanner(System.in);
//        String str=scan.nextLine();
//        int max=0;
//        int i=0;
//        int j=0;
//        int store1=0;
//        int store2=str.length()-1;
//        while(i<str.length() && j<str.length()){
//            if(str.charAt(j)==' '){
//                if(max<j-i){
//                    max=j-i;
//                    store1=i;
//                    store2=j;
//                    j++;
//                }
//                i=j+1;
//            }
//            else j++;
//        }
//        if(max<j-i){
//            store1=i;
//            store2=j-1;
//        }
//        for(int k=store1;k<=store2;k++){
//            System.out.print(str.charAt(k));
//        }
//        String s="YZBCA";
//        for(int i=0;i<s.length();i++){
//            System.out.print((char)(((s.charAt(i)-65)+2)%26+65));
//        }
    }
    static void string1(String str){
        int l=0;
        int r=str.length()-1;
        /*while(l<str.length() && r>=0){
            if((('a' <= str.charAt(l) && str.charAt(l) <= 'z') ||
                    ('0' <= str.charAt(l) && str.charAt(l) <= '9')) &&
                    (('a' <= str.charAt(r) && str.charAt(r) <= 'z') ||
                            ('0' <= str.charAt(r) && str.charAt(r) <= '9'))){
                System.out.print(str.charAt(r--));
                l++;
            } else{
                if(!(('a'<=str.charAt(l) && 'z'>=str.charAt(l)) || ('0'<=str.charAt(l) && '9'>=str.charAt(l)))) System.out.print(str.charAt(l++));
                else if (!(('a'<=str.charAt(r) && 'z'>=str.charAt(r)) || ('0'<=str.charAt(r) && '9'>=str.charAt(r))) ){
                    r--;
                }

            }
        }*/
        while (l < str.length() && r>=0) {
            if (isAlphaNumeric(str.charAt(l)) && isAlphaNumeric(str.charAt(r))) {
                System.out.print(str.charAt(r--));
                l++;
            } else {
                if (!isAlphaNumeric(str.charAt(l))) System.out.print(str.charAt(l++));
                if (!isAlphaNumeric(str.charAt(r))) r--;
            }
        }
    }
    static boolean isAlphaNumeric(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }
    static boolean sum_of_digit(int n){

        return (n!=0) ? (n%9!=0) ? (n%9==1) : false : false;
    }
    static int sum(int n){
        int sum=0;
        while(n>0){
            sum+=(n%10);
            n/=10;
        }
        return sum;
    }
    static void output(String n){
        ArrayList arr=new ArrayList();
        int sum=0;
        for (int i = 0; i < n.length(); i++) {
            char c=n.charAt(i);
            if(n.charAt(i)>='a' && n.charAt(i)<='z'){
                sum=0;
                arr.add(n.charAt(i));
                continue;
            }
            else{
                sum = sum*10 + c-'0';
            }
            arr.add(sum);
        }
        for(int i=0;i<arr.size();i++){
            Object obj=arr.get(i);
            char c=' ';
            if(obj instanceof Character && (char)obj>='a' && (char)obj<='z'){
                c=(char)obj;
            }
            else if(obj instanceof Integer){
                for (int j = 0; j < (int)obj; j++) {
                    System.out.print(c);
                }
            }
        }
    }
    public static void string_5(String s){
        int count=0;
        char c=s.charAt(0);
        for(int i=0;i<s.length();i++){
            if(c==s.charAt(i)){
                count++;
            }
            else{
                System.out.print(c);
                System.out.print(count);
                c=s.charAt(i);
                count=1;
            }
        }
        System.out.print(c);
        System.out.println(count);
    }
    public static void String2(String str){
        String[] s=str.split(" ");
       // System.out.println(Arrays.toString(s));
//        for(int i=s.length-1;i>=0;i--){
//            System.out.print(s[i]+" ");
//        }
        for (int i = 0; i < s.length; i++) {
            int len=s[i].length();
            for(int j=len-1;j>=0;j--){
                System.out.print(s[i].charAt(j));
            }
            System.out.print(" ");
        }
    }
    public static void pattern1(String s){
        int n=s.length();
        int p=(n/2)+1;
        int k=0;
        for (int i = 1; i <= n; i++) {
            for(int j= 1;j<=n;j++){
                if(p==j || p==(n-j+1)){
                    System.out.print(s.charAt(k));
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
            k++;
            if(i<=n/2) p--;
            else p++;
        }
    }
    public static void pattern2(String s){
        int s1=s.length()*2-2;
        for (int i = 0; i < s.length(); i++) {
            System.out.print(" ".repeat(s1));
            for (int j = i; j >=0 ; j--) {
                System.out.print(s.charAt(j));
            }
            s1-=2;
            System.out.println();
        }
    }
}
class Problem99{
    public static void main(String[] args) {
        Map<Integer,Integer>  m=new HashMap<>();
        int[] a={3,3,3,2,2,1,1};
        for(int i:a){
            m.put(i,m.getOrDefault(i,0)+1);
        }
       for(Map.Entry<Integer,Integer> s:m.entrySet()){
           System.out.println(s.getValue() +" "+ s.getKey());
       }
    }
}
class A{
    int x=10;
}
class B extends A{
    int x=20;
}
class M{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();

        int[] arr=new int[n];
        int count=0;
        for (int i = 0; i < n; i++) {
            arr[i]=scan.nextInt();
            if(arr[i]==1) count++;
        }
        int max=Integer.MIN_VALUE;
        System.out.println(max);
        int max_count=0;
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                max_count++;
            }
            else {
                max_count=0;
            }
            if (max<max_count) {
                max = max_count;
            }
        }
        System.out.println(max==count ? 0 : count-max);

    }
}
