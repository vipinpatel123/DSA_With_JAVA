package dsa.recdemo;

public class Example {
    public static void method2(int n){
        System.out.println("Good Evening");
    }
    public static void method1(){
        int x=10;
        method2(x);
        System.out.println("Good Afternoon!");
    }

    public static void main(String[] args) {
        int y=5;
        method1();
        System.out.println("Good Morning!");
    }
}
