public class Main1 {
    void print(){
        System.out.println("hello");
    }
}
class pattern77{
    public static void main(String[] args) {
        int n=5;
        for (int i = 0; i < 5; i++) {
            System.out.print(" ".repeat(n-i-1));
            for (int j = 0; j <= i; j++) {
                System.out.printf("%2s",j==0 || j==i ? "*" : " ");
            }
            System.out.println();
        }
    }
}
