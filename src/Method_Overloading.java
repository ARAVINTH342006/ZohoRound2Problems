import java.util.Scanner;

public class Method_Overloading {
    public boolean check(int n){
        return n<35;
    }
    public char check(double total){
        return total>=450 ? 'A' : total>=350 ? 'B' : total>=175 ? 'C' : 'E';
    }
    public static void main(String[] args) {
        int[] student_Mark=new int[5];
        Method_Overloading obj=new Method_Overloading();
        Scanner scan=new Scanner(System.in);
        for(int i=0;i<5;i++) student_Mark[i]=scan.nextInt();
        String store="pass";
        for(int i:student_Mark){
            if(obj.check(i)){
                store="fail";
                break;
            }
        }
        double total=0.0;
        for(int s:student_Mark) total+=s;
        System.out.println("Result:"+ store);
        System.out.println("Total_mark:"+total);
        System.out.println("Grade:"+ ((store.equals("fail")) ? "No grade" :obj.check(total)));
    }
}
