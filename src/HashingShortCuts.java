import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.*;

public class HashingShortCuts {
    public static void main(String[] args) {
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        groupAnagram(strs);
    }
    public static void groupAnagram(String[] strs){
        HashMap<String, List<String>> map=new HashMap<>();
        for(String s:strs){
            char[] c=s.toCharArray();
            Arrays.sort(c);
            String s1=new String(c);
            map.merge(s1,new ArrayList<>(Arrays.asList(s)),(old,n)->{
                old.addAll(Arrays.asList(s));
                return old;
            });
        }
        System.out.println(map);
        List<List<String>> lst=new ArrayList<>();
        for(String s:map.keySet()){
            lst.add(map.get(s));
        }
        System.out.println(lst);
    }
}
