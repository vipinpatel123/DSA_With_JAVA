package dsa.recdemo;

public class RecEx3 {
    public static void greetings(int n){
        if(n<=0){
            return;
        }
        System.out.println("Hello");
        greetings(n-1);
        System.out.println("Bye");
    }

    public static void main(String[] args) {
        greetings(3);
    }
}
