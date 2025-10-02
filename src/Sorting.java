import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        int[] arr={3,1,5,4,2};
        //bubble_sort(arr);
        //selection_Sort(arr);
        insertion_Sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void bubble_sort(int[] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j< arr.length-i-1;j++){
                if(arr[j]>arr[j+1]) swap(j,j+1,arr);
            }
        }
    }
    public static void selection_Sort(int[] arr){
        int max=0;
        for (int i = 0; i < arr.length ; i++) {
            for (int j = 0; j < arr.length-i-1; j++) {
                if(arr[j] > arr[j+1]) {
                    max = j;
                }
            }
            swap(max ,arr.length-i-1,arr);
        }
    }
    public static void insertion_Sort(int[] arr){
        for(int i=1; i<=arr.length-1; i++){
            for (int j = i; j > 0 ; j--) {
                if(arr[j-1]>arr[j]) swap(j-1,j,arr);
                else break;
            }
        }
    }
    public static void swap(int a,int b,int[] arr){
        arr[a] = arr[a] + arr[b] - ( arr[b] = arr[a] );
    }
}
