import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

import static java.util.stream.IntStream.*;

public class Pattern1 {
    public static void main(String[] args) {
        //pattern1(new Scanner(System.in).nextInt());
        //pattern3_2(10);
        int[][] array={{1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                      {36, 37, 38, 39, 40, 41, 42, 43, 44, 11},
                {35, 64, 65, 66, 67, 68, 69, 70, 45, 12},
                {34, 63, 84, 85, 86, 87, 88, 71, 46, 13},
                {33, 62, 83, 96, 97, 98, 89, 72, 47, 14},
                {32, 61, 82, 95, 100, 99, 90, 73, 48, 15},
                {31, 60, 81, 94, 93, 92, 91, 74, 49, 16},
                {30, 59, 80, 79, 78, 77, 76, 75, 50, 17},
                {29, 58, 57, 56, 55, 54, 53, 52, 51, 18},
                {28, 27, 26, 25, 24, 23, 22, 21, 20, 19}};
        //pattern_4(array);
        //System.out.println("\n"+Arrays.deepToString(array));
       // pattern_4_copystorage(15);
        //pattern8(6);
        //strPattern1("basic");
        //pattern9(5);
        // pattern19(5);
       pattern19(5);
        //pattern18("zohocorporationteam");
       // pattern_col_min(array);
        pattern5(5);
    }
    static void pattern1(int n){
        for (int i = 0; i < n; i++) {
            System.out.print(" ".repeat(n-i));
            for (int j = 0; j <=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = 0; i < n-1; i++) {
            System.out.print(" ".repeat(i+1));
            for (int j = 0; j < n-1-i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern2_om(){
        for(int i=1;i<=7;i++){
            for(int j=1;j<=7;j++){
                System.out.print(i==4 || j==4 || (j==1 && i<4) || (i==1 && j>4) || (i==7 && j<4) || (j==7 && i>4) ? "* " :"  ");
            }
            System.out.println();
        }
    }
    static void pattern3_2(int n){
        for (int i = 0; i <= n; i++) {
            System.out.print(i!=0 && i!=n? "  ".repeat(n-i) : "");
            for (int j = 0; j < (i==0 || i==n ? n : 1); j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern_4(int[][] array){
        int rowstart = 0;
        int columnstart = 0;
        int rowend = array.length - 1;
        int columnend = array[0].length - 1;

        while(rowstart <= rowend || columnstart <= columnend){

            while(columnstart <= columnend) System.out.print(array[rowstart][columnstart++]+" ");

            columnstart = rowstart++;

            while(rowstart <= rowend) System.out.print(array[rowstart++][columnend]+" ");

            columnend = columnend - 1;

            while(columnend >= columnstart) System.out.print(array[rowend][columnend--]+" ");

            columnend = --rowend;

            rowstart = columnstart + 1;

            while(rowend >= rowstart) System.out.print(array[rowend--][columnstart]+" ");

            columnstart++;

            rowend = columnend;
        }
    }
    static void pattern_4_copystorage(int n){
        int rowstart = 0;
        int columnstart = 0;
        int rowend = n-1;
        int columnend = n-1;
        int[][] array = new int[n][n];
        int i = 1;
        while(rowstart <= rowend || columnstart <= columnend){

            while(columnstart <= columnend) array[rowstart][columnstart++]=i++;

            columnstart = rowstart++;

            while(rowstart <= rowend) array[rowstart++][columnend]=i++;

            columnend = columnend - 1;

            while(columnend >= columnstart) array[rowend][columnend--]=i++;

            columnend = --rowend;

            rowstart = columnstart + 1;

            while(rowend >= rowstart) array[rowend--][columnstart]=i++;

            columnstart++;

            rowend = columnend;
        }
        for (int[] ints : array) {
            int bound = array[0].length;
            range(0, bound).mapToObj(k -> ints[k] + " ").forEachOrdered(System.out::print);
            System.out.println();
        }
    }
    static void pattern5(int n){
        for (int i = 1; i <= n; i++) {
            System.out.print(" ".repeat(n-i));
            for (int j = 1; j <= (i+(i-1)); j++) {
                System.out.print("+");
            }
            System.out.println();
        }
    }
     static void pattern6(int n){
        System.out.print(" ".repeat(n));
        System.out.print(" "+0+"\n");
        for (int i = 1; i <= n; i++) {
            System.out.print(" ".repeat(n-i));
            int count=i;
            for(int j=0;j <= i;j++){ System.out.print(" "+(count--)+" ");}
            count=1;
            for (int j = 0; j < i; j++){ System.out.print((count++)+" ");}
            System.out.println();
        }
    }

    static void pattern7(int n) {
            // First row
            System.out.println(" ".repeat(n) + "  0");

            for (int i = 1; i <= n; i++) {
                System.out.print(" ".repeat((n - i)+(i-1))); // Leading spaces

                int count = i;
                for (int j = 0; j <= i; j++) System.out.print(" "+count-- ); // Left decreasing part

                for (int j = 1; j <= i; j++) System.out.print(" "+j ); // Right increasing part

                System.out.println(); // Move to next line
            }
    }
    static void pattern8(int n){
        int row;
        int col;
        int num=1;
        int[][] arr=new int[n][n];
        for(int i=0;i<n;i++){
            row=i;
            col=0;
            while(i<n){
                arr[row][col]=num++;
                row++;
                col++;
            }
        }
        for (int[] r : arr) {
            for (int val : r) System.out.print(val > 0 ? val + " " : " ");
            System.out.println();
        }


    }
    static void strPattern1(String n){
        for (int i = 0; i < n.length(); i++) {
            int j=0;
            int mid=n.length()/2;
            System.out.print(" ".repeat((n.length()-1)-i));
            while((j++)<=i){
                System.out.print(n.charAt((mid++)%(n.length())));
            }
            System.out.println();
        }
    }
    static void pattern9(int n){
        int odd=1;
        int even=2;
        for (int i = 0; i <= n; i++) {
            System.out.print(" ".repeat(n-i));
            for (int j = 0; j < i; j++) {
                System.out.print(i%2==0 ? even: odd);
                if(i%2==0) even+=2;
                else odd+=2;
            }
            System.out.println();
        }
    }
    static void pattern10(int n){
        int[][] arr=new int[n][n];
        int rstart=0;
        int rend=n-1;
        int cstart=0;
        int cend=n-1;
        int k=1;
        while (rstart<=rend || cstart<=cend){
            while (rstart<=rend) arr[rstart++][cstart]=k++;
            rstart=cstart;
            int a=++cstart;
            while (cstart<=cend) arr[rend][cstart++]=k++;
            cstart=a;
            int b=--rend;
            while (rstart<=rend) arr[rend--][cend]=k++;
            int c=--cend;
            rend=b;
            while(cstart<=cend) arr[rstart][cend--]=k++;
            cend=c;
            rstart++;
        }
        for(int[] i:arr){
            for (int j:i) System.out.print(j+" ");
            System.out.println();
        }

    }
    static void pattern11(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(call(i,j,n) ? "*" : " ");
            }
            System.out.println();
        }
    }
    static boolean call(int i,int j,int n){
       return  (i==0 || i==n-1 || j==0 || j==n-1 || i==j || i==(n-1)-j);
    }
    static void pattern12(int n){
        int odd=n-1;
        int even=n-1;
        for (int i = 1; i <=n; i++) {
            System.out.print(" ".repeat(2*(n-(i-1))));
            for (int j = 1,store=(int) Math.pow(i,(i%2==0) ? even-- : odd--); j <=n ; j++) {
                System.out.print(i%2==0 ? store-- : store++);
            }
            System.out.println();
        }
    }
    static void pattern15(int n){
        int[][] store=new int[n][n];
        int count=1;
        for (int i = 0; i < n ; i++) {
            if (i % 2 == 0){
                for (int j = n-1; j >=0; j--) {
                    store[j][i]=count++;
                }
            }
            else{
                for (int j = 0; j < n; j++) {
                    store[j][i]=count++;
                }
            }
        }
        System.out.println(Arrays.deepToString(store));
    }
    static void pattern16(int n){
        for(int i=1;i<=n;i++){
            for(int j=i;j<n+i;j++){
                System.out.print(j>n ? j%n : j);
            }
            System.out.println();
        }
    }
    static void pattern17(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.printf("%3s", check(i,j,n) ? "*" : " ");
            }
            System.out.println();
        }
    }
    static void pattern18(String n){
        int k=0;
        int l=(n.length()/3)+(n.length()%3);
        for(int i=1;i<=l;i++){
            for(int j=1;j<=l;j++){
                System.out.printf("%3s", check(i,j,l) ? n.charAt(k++) : " ");
            }
            System.out.println();
        }
    }
    static boolean check(int i,int j,int n){
        return i==1 || i==7 || (n-i+1)==j;
    }
    static void pattern19(int n){
        for(int i=1;i<=n;i++){
            System.out.printf(" ".repeat(2*n-i));
            for(int j = (n-i+1) ; j < (n+i) ; j++){
                System.out.printf("%d",Math.abs((n+1)-j));
            }
            System.out.println();
        }
    }
    public static void pattern_col_min(int[][] arr){
        for(int i=0;i<arr[0].length;i++){
            int min=Integer.MAX_VALUE;
            for(int j=0;j<arr.length;j++)  if(min>arr[j][i]) min=arr[j][i];
            System.out.print(min+" ");
        }
    }
}


