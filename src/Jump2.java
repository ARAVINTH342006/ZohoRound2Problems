public class Jump2 {
    public static void main(String[] args) {
        int[] arr={2,3,1,1,4};
        int count=0;
        int min=Integer.MAX_VALUE;
        System.out.println(fun(0,arr,count,min,0));
    }
    public static int fun(int i,int[] arr,int count,int min,int store){
        if(arr[i]==0){
            return 0;
        }
        if(i>=arr.length-1){
           return count;
        }
        for(int j=1;j<=arr[i];++j){
            return fun(i+j,arr,count+1,min,store);
        }
        return Math.min(min,store);
    }
}
