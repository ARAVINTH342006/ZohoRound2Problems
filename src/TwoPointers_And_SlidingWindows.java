import java.util.*;

public class TwoPointers_And_SlidingWindows {
    public static void main(String[] args) {
        Set<Integer> s;
        String s1="aaabbccbbbddccc";
//        int k=2;
//        int l=0;
//        int r=0;
//        int maxLen=0;
//        String store="";
//        Map<Character,Integer> m=new HashMap<>();
//        while(r<s1.length()){
//            m.put(s1.charAt(r),m.getOrDefault(s1.charAt(r),0)+1);
//            if(m.size()>k){
//                m.put(s1.charAt(l),m.getOrDefault(s1.charAt(l),0)-1);
//                if(m.get(s1.charAt(l))==0){
//                    m.remove(s1.charAt(l));
//                }
//                l++;
//            }
//            if(m.size()<=k){
//                maxLen=Math.max(maxLen,r-l+1);
//                store=s1.substring(l,r+1);
//            }
//            r++;
//        }
//        System.out.println(maxLen);
//        System.out.println(store);
        String s2="baaba";
        //containing_Tree_char(s2);
        //arrange(s2);
        //isPalindrome("race a car");
        isSubsequence("abc","ahbgdc");
    }
    public static void containing_Tree_char(String s){
        List<List<String>> l=new ArrayList<>();
        String store="";
        int len=s.length();
        for (int i = 0; i <len ; i++) {
            Set<Character> s1=new HashSet<>();
            for (int j = i; j < len; j++) {
                s1.add(s.charAt(j));
                if(s1.size()<=3){
                    store=s.substring(i,j+1);
                }
                if(s1.size()==3){
                    l.add(store.lines().toList());
                    break;
                }
            }
        }
        System.out.println(l);
    }
    public static void arrange(String s){
        int len=s.length();
        char[] c=s.toCharArray();
        int l=0;
        int r=l+1;
        while(l<len-1){
            r=l+1;
            if(c[l]==c[r]){
               while(r<len){
                   if(c[l]!=c[r]){
                       char temp=c[l+1];
                       c[l+1]=c[r];
                       c[r]=temp;
                       r=l+1;
                       break;
                   }
                   else if(r==(len-1)){
                       System.out.println("[]");
                       return;
                   }
                   r++;
               }

            }
            if(c[l]!=c[r]) {
                l++;
            }
        }
        System.out.println(Arrays.toString(c));
    }
    public static boolean isPalindrome(String s) {
        int l=0;
        int r=s.length()-1;
        String store=s.toLowerCase();
        while(l<r){
            char store1=store.charAt(l);
            char store2=store.charAt(r);
            if(check(store1) && check(store2)){
                if(store1!=store2){
                    return false;
                }
                else{
                    l++;
                    r--;
                }
            }
            else{
                if(!check(store1)){
                    l++;
                }
                if(!check(store2)){
                    r--;
                }
            }

        }
        return true;
    }
    public static boolean check(char c){
        return 'a'<=c && c<='z';
    }
    public static void isSubsequence(String s, String t) {
        List<Character> l=new ArrayList<>();
        List<List<String>> l1=new ArrayList<>();
        char[] c=t.toCharArray();
        fun(0,c,t.length(),l,l1);
        char[] c1=s.toCharArray();
//        for (int i = 0; i < l1.size(); i++) {
//            if(){
//                System.out.println(true);
//                return;
//            }
//        }
        System.out.println(l);
       // System.out.println(false);

    }
    public static void fun(int i,char[] c,int n,List<Character> l, List<List<String>> l1){
        if(i>=n){
            List<String> temp = new ArrayList<>();
            for (char ch : l) {
                temp.add(String.valueOf(ch));
            }
            l1.add(new ArrayList<>(temp));
            return;
        }
        l.add(c[i]);
        fun(i+1,c,n,l,l1);
        l.remove(l.size() - 1);
        fun(i+1,c,n,l,l1);
    }
}
class Reorganise_String{
    public static void main(String[] args) {
        String str="bba";
        char[] ch=str.toCharArray();
        int[] freq=new int[26];
        int max=0;
        char max_char=' ';
        for(char c:ch){
            freq[c-'a']++;
            if(max<freq[c-'a']){
                max=freq[c-'a'];
                max_char=c;
            }
        }
        int len=str.length();
        if(max > ((len+1)/2)){
            System.out.println("");
            return;
        }
        char[] result=new char[len];
        int i=0;
        while (max>0) {
           result[i]=max_char;
           i+=2;
           --max;
            freq[max_char-'a']--;
        }

        for (int j = 0; j < 26; j++) {
            while (freq[j]>0){
                if(i>=len){
                    i=1;
                }
                result[i]=(char)(j+97);
                freq[j]--;
                i+=2;
            }
        }
        System.out.println(Arrays.toString(result));
    }

}
class Problem{
    public static void main(String[] args) {
//        String[] str="Hi hello this is        aravinth                    ".split(" ");
//        System.out.println(Arrays.toString(str));
//        String result="";
//        int max=Integer.MIN_VALUE;
//        for(String s:str){
//            if(max<s.length()){
//                max=s.length();
//                result=s;
//            }
//        }
//        for (int i = str.length-1; i >= 0; i--) {
//            if(str[i]!=""){
//                System.out.print(str[i]+" ");
//            }
//        }
//        System.out.println("\n"+result);
        max_subarray();
    }
    public static void max_subarray(){
        int[] arr={-2,8,4,-3,4,6,5,2,3};
        int max=Integer.MIN_VALUE;
        int l=0;
        int r= arr.length;
        for (int i = 0; i < arr.length; i++) {
            int sum=0;
            for (int j = i; j < arr.length; j++) {
                sum+=arr[j];
                if(max<sum){
                    max=sum;
                    l=i;
                    r=j;
                }
            }
        }
        System.out.println(max);
        for (int i = l; i <= r; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
class DiagonalZigZag {

    public static void diagonalWavePrint(int[][] a) {
        int r = a.length;
        int c = a[0].length;
        int rs = 0, cs = 0;
        int dir = 1; // 1 = upward, 0 = downward

        while (rs < r && cs < c) {
            if (dir == 1) {
                // Upward direction ↗
                int i = rs;
                int j = cs;
                while (i >= 0 && j < c) {
                    System.out.print(a[i][j] + " ");
                    i--;
                    j++;
                }

                // Move to next start point
                if (cs < c - 1) {
                    cs++;
                } else {
                    rs++;
                }

                dir = 0; // change direction
            } else {
                // Downward direction ↙
                int i = rs;
                int j = cs;
                while (i < r && j >= 0) {
                    System.out.print(a[i][j] + " ");
                    i++;
                    j--;
                }

                // Move to next start point
                if (rs < r - 1) {
                    rs++;
                } else {
                    cs++;
                }

                dir = 1; // change direction
            }
        }
    }

    public static void main(String[] args) {
        int[][] a = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Zigzag Diagonal Traversal:");
        diagonalWavePrint(a);
    }
}

