package dsacode.stackexamples7;

public class Demo {
    public static void m1(){
        System.out.println("In m1...");
    }
    public static void m2(){
        System.out.println("In m2...");
        m1();
        System.out.println("Back to m2...");
    }
    public static void m3(){
        System.out.println("In m3...");
        m2();
        System.out.println("Back to m3...");
    }
    public static void main(String[] args) {
        System.out.println("In main...");
        m3();
        System.out.println("Back to main...");
    }
}
