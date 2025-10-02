public class searching {
    public static void main(String[] args) {
        int[] array={1,2,4,9,5,6,7};
        //System.out.println(linear_search(array,8));
        int[][] arr={
                {1,3,7,8,78},
                {4,6,15},
                {32,12},
                {21,23,57,90,61,13}
        };
        int target=1;
        //System.out.println(java.util.Arrays.toString(search(arr,target)));
        int[][] a={
                {1,2,3,4,5},
                {6,7,8,9,10},
                {11,12,13,14,15},
                {16,17,18,19,20},
                {21,22,23,24,25}
        };
        System.out.println(java.util.Arrays.toString(search2d(a,target)));
    }
    static int linear_search(int[] array,int target){
        for(int i=0;i<array.length;i++) if(array[i]==target) return i;
        return -1;
    }
    static int[] search(int[][] arr,int target){
        for (int i = 0; i < arr.length; i++)
            for (int j = 0; j < arr[i].length; j++) if(arr[i][j]==target) return new int[]{i,j};
        return new int[]{-1,-1};
    }
    static int[] search2d(int[][] a,int target){
        int row=0;
        int col=a[0].length-1;
        while(row<a.length && col>=0){
            if(a[row][col]==target) return new int[]{row,col};
            else if(a[row][col]>target) --col;
            else ++row;
        }
        return new int[]{-1,-1};
    }
}
