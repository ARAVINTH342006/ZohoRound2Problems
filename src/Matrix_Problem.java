import java.util.Arrays;
import java.util.Scanner;

public class Matrix_Problem {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
      int n=scan.nextInt();
        int[][] arr=new int[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) arr[i][j]=scan.nextInt();
        transpose(arr);
//        int r= scan.nextInt();
//        int c=scan.nextInt();
//        int element=scan.nextInt();
//        int g=r*c;
//        if(element%r==1 || element<=r || (element>=g && element>g-r)) System.out.println("Yes");
//        else System.out.println("No");
        //System.out.println(matrix(r,c,element) ? "YES" : "NO");
    }
    public static void transpose(int[][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++) {
                arr[i][j]=arr[i][j]+arr[j][i]-(arr[j][i]=arr[i][j]);
            }
        }
        System.out.println(Arrays.deepToString(arr));
        for(int i=0;i< arr.length;i++) {
            reverse(i,arr.length-1,arr);
        }
        for(int[] i:arr){
            for(int j:i){
                System.out.printf("%4d",j);
            }
            System.out.println();
        }
    }
    public static void reverse(int s,int e,int[][] arr){
        for(int i=s,j=0,k=e ;j<k ;j++,k--){
            arr[j][i]=arr[j][i]+arr[k][i]-(arr[k][i]=arr[j][i]);
        }
    }
    public static boolean matrix(int r,int c,int e){
        if(e<=5) return true;
        else if(e>20) return true;
        else if(e>r)  return (e%r)==1;
        else return false;
    }
}
