import java.util.ArrayList;
import java.util.Arrays;
public class Array {
    public static void main(String[] args) {
        int[] arr = {4,3,2,1};
//        ArrayList<ArrayList<Integer>> array = even_odd(arr);
//        for(ArrayList<Integer> a:array){
//           System.out.println(a);
//        }
        int[] arr1={2,2,1,2,1,1,2,1,1,4,4,4,4,4,3,3,3,3,3,2};
        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.binarySearch(arr1,2));

//        product_Of_Array(arr);
//       System.out.println(max_Count_Element(arr1));;
//        rotate_array(arr,10);
//        System.out.println(Arrays.toString(arr));
         sorted_Indxes(arr);
    }

    static ArrayList<ArrayList<Integer>> even_odd(int[] array){
        ArrayList<Integer> arr1=new ArrayList<>();
        ArrayList<Integer> arr2=new ArrayList<>();
        ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if(array[i] % 2 == 0) arr1.add(array[i]);
            else arr2.add(array[i]);
        }
        arr.add(arr1);
        arr.add(arr2);
        return arr;
    }
     static void product_Of_Array(int[] arr){

        int[] left=new int[arr.length];

        for (int i = 0; i < arr.length; i++) {

            int p1=1;

            int p2=1;

            for (int j = 0; j < i ; j++) p1*=arr[j];

            for (int j = arr.length-1; j > i ; j--) p2*=arr[j];

            left[i]=p1*p2;

//            int[] left = new int[arr.length];
//            int temp = 1;
//
//// First pass: calculate prefix products
//            for (int i = 0; i < arr.length; i++) {
//                left[i] = temp;
//                temp *= arr[i];
//            }
//
//// Second pass: calculate suffix products and multiply
//            temp = 1;
//            for (int i = arr.length - 1; i >= 0; i--) {
//                left[i] *= temp;
//                temp *= arr[i];

        }

        System.out.println(Arrays.toString(left));

    }
    static int  max_Count_Element(int[] n){
        int count=0;
        int candidate=-1;
        for(int i:n){
           if(count==0){
               candidate=i;
               ++count;
           }
           else{
               if(i==candidate) ++count;
               else --count;
           }
        }
        return candidate;
    }
    static void rotate_array(int[] arr,int k){
        k = k % (arr.length);
        reverse(arr,0, arr.length-1);
        reverse(arr,0,k-1);
        reverse(arr,k, arr.length-1);
    }
    static void reverse(int[] arr,int start,int end){
        for(int i=start,j=end;i<j;i++,j--)  arr[i]=arr[i]+arr[j]-(arr[j]=arr[i]);
    }
    static void sorted_Indxes(int[] arr1){
        int[] arr=new int[arr1.length];
        System.out.println(Arrays.toString(arr));
        int[] arr2=new int[arr1.length];
        for(int i=0;i< arr1.length;i++) arr2[i]=arr1[i];
        System.out.println(Arrays.toString(arr2));
        for(int i=0;i< arr1.length;i++){
         int flag=0;
            for(int j=i+1;j< arr1.length;j++){
                if(arr2[i]>arr2[j]) {
                    arr2[i] = arr2[i] + arr2[j] - (arr2[j] = arr2[i]);
                    flag=1;
                }
            }
            if(flag==0) break;
        }
        for(int i=0,j=0;i<arr1.length && j< arr2.length;j++){
            if(arr2[i]==arr1[j]) {
                arr[i++]=j;
                j=-1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
