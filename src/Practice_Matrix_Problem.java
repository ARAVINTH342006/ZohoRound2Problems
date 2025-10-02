import java.util.*;

public class Practice_Matrix_Problem {
    public static void main(String[] args) {
        int[][] arr={{1,6,11,16,21},
                {2,7,12,17,22},
                {3,8,13,18,23},
                {4,9,14,19,24},
                {5,10,15,20,25}};
        //snake_Pattern(arr);
//        String str="zohocompany";
//        sorted(str);
        int[] a={1,1,2,7,8,9,9,8,4,5,2,5,8};
        duplicte(a);
    }
    public static void snake_Pattern(int[][] arr){
      boolean check=true;
      int arr_len= arr.length;
      for(int i=0;i<arr_len;i+=2){
          if(check){
              for(int j=0;j<arr_len;j++){
                  System.out.println(arr[i][j]+" ");
              }
          }
          else{
              for(int j=arr_len-1;j>=0;j--){
                  System.out.println(arr[i][j]+" ");
              }
          }
          check=(!check);
      }
    }
    public static void sorted(String s){
        int[] n=new int[26];
        int len=s.length();
        for (int i = 0; i < len; i++) {
            n[s.charAt(i)-97]++;
        }
        for (int i = 0; i < 26; i++) {
            int carry=n[i];
            if(carry!=0){
                char store=(char)(i+65);
                for (int j = 0; j < carry; j++) {
                    System.out.print(store);
                }
            }
        }
    }
    public static void duplicte(int[] arr){
        HashMap<Integer,Integer> m=new HashMap<>();
        List<Integer> s=new ArrayList<>();
        for (int i:arr){
            if(!s.contains(i)) s.add(i);

        }
        System.out.println(s);
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        for (int i:arr){
            m.put(i, m.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer> e:m.entrySet()){
            if(e.getValue()==1){
                System.out.println(e.getKey());
            }
        }
        System.out.println(m.keySet());
        System.out.println(m.values());
    }
}
