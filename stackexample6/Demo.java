package dsa.stackexample6;

public class Demo {
    public static void m2(){
        System.out.println("Inside m2");
    }
    public static void m1(){
        System.out.println("Inside m1");
        m2();
        System.out.println("Back to m1");
    }

    public static void main(String[] args) {
        System.out.println("Inside main");
        m1();
        System.out.println("Back to main");
    }
}
