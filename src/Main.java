import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        /*System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
            //Scanner scan=new Scanner(System.in);

        }
        int n=17;
        int mark=8;
        System.out.println(n>18 ? mark>3 ? true : false : mark>6 ? true : false);*/
        int a=10;
        int b=51;
        System.out.println(a);
        System.out.println(b);
        a=a+b-(b=a);
        System.out.println(a);
        System.out.println(b);
        System.out.println(digit_count(b));
    }
    public static int digit_count(int n){
        return (n==0) ? 0 : (int)Math.log10(n)+1;
    }
}