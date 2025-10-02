import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;
import java.util.ArrayList;
import java.util.Collection;
public class HashLearning {
    public static void main(String[] args) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int[] arr={1,2,3,1,1,1,0};
        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        System.out.println(map);
        for(int i:map.keySet()){
            System.out.println(i +" "+map.get(i));
        }
        map.remove(1);;
        System.out.println(map);
//        if(map.containsKey(2)){
//            System.out.println(map.get(2));
//        }
//        System.out.println(map.size());
//        HashMap<String,Integer> m=new HashMap<>();
//       String[] str={"apple","apple","Banana","orange","orange","mango"};
//        for(String s:str){
//            m.put(s,m.getOrDefault(s,0)+1);
//        }
//        System.out.println(m);
//        for(String s:m.keySet()){
//            System.out.println(s +" "+m.get(s));
//        }
//        m.put("apple",m.get("apple")+1);
//        m.putIfAbsent("kevi",10);
//        System.out.println(m);
//        m.merge("apple",1,Integer::sum);
//        System.out.println(m);
//       List<Integer> lst=new ArrayList<>();
//       lst.add(4);
//       lst.add(5);
//       List<Integer> lst1=new ArrayList<>();
//       lst1.add(01);
//       lst1.add(10);
//       lst.addAll(lst1);
//        System.out.println(lst);
//        HashMap<String,List<Integer>> m1=new HashMap<>();
//        m1.merge("even",new ArrayList<>(Arrays.asList(2)),(oldlist,newlist) ->{
//            oldlist.addAll(newlist);
//            return oldlist;
//        });
//        System.out.println(m1);
//        m1.merge("even",new ArrayList<>(List.of(4,5,6)),(oldl,newl)->{
//            oldl.addAll(newl);
//            return oldl;
//        });
//        System.out.println(m1);
//        m1.merge("odd",new ArrayList<>(4),(old,nw)->{
//           old.addAll(nw);
//           return old;
//        });
//        m1.merge("odd",new ArrayList<>(List.of(5,7,8)),(old,nw)->{
//            old.addAll(nw);
//            return old;
//        });
//        System.out.println(m1);
//        System.out.println(m);
//        m.computeIfPresent("Banana",(k,v)->v+2);
//        System.out.println(m);
//        Map<String,Integer> sortedByKey=new TreeMap<>(m);
//        System.out.println(sortedByKey);
//        m.entrySet()
//                .stream()
//                .sorted(Map.Entry.comparingByValue())
//                .forEach(entry->System.out.print(entry.getKey()+" "));
//        System.out.println(m);
//        System.out.println(pageCount(6,5));
    }
    public static int pageCount(int n, int p) {
        // Write your code here
        int min=0;
        if(p==1 || p==n || (p==n-1 && (n%2==1))) return min;
        if( (p==n-1 && (n%2==0))) return min+1;
        min++;
        for(int i=2;i<=n;i+=2){
            if(p==i || p==i+1 || p==(n-i) || p==(n-i-1)){
                return min;
            }
            min++;
        }
        return min;
    }

}
