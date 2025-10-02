import java.lang.reflect.Array;
public class Anagram {
    public static void main(String[] args) {
        String str1="aaagram";
        String str2="mgraaaa";
        int[] number={1,2,3,4,5,6,7,8,9};
        //System.out.println(check_Anagram_or_not(str1,str2));
        for(int element:check_even_or_odd(number)) System.out.print(element+",");;
        //System.out.print("\n"+check_palindrom(str1,str2));
        String str3="how are you";
        reverse_print_string(str3);
    }
    static boolean check_Anagram_or_not(String str1,String str2){
        int[] array=new int[26];
        if(str1.length()!=str2.length()) return false;
        for(int i=0;i<26;i++) array[i]=0;
        for (int i = 0; i < str1.length(); i++) {
            if(++array[str1.charAt(i) - 'a']>=3) return false;
            array[str2.charAt(i) - 'a']--;
        }
        for (int i = 0; i < 26; i++) if(array[i] != 0) return false;
        return true;
    }
    static int[] check_even_or_odd(int[] number){
        for (int i = 0; i < number.length; i++) number[i] = number[i]%2==0 ? 1 : 0;
        return number;
    }
    static boolean check_palindrom(String str1,String str2){
        int i=0;
        if(str1.length()!=str2.length()) return false;
        while(i<str1.length()) {
            if (str1.charAt(i) != str1.charAt((str2.length()-1) - i)) return false;
            ++i;
        }
        return true;
    }
    static void reverse_print_string(String str){
        for (int i = 0, store = 0; i <= str.length(); i++) if (str.charAt(i) == ' ' || i == str.length()) {
            for (int j = i - 1; j >= store; System.out.print(str.charAt(j--))); store = i + 1;
        }
    }
}

