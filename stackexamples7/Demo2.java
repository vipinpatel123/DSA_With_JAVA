package dsacode.stackexamples7;

public class Demo2 {

    public static void m3(){
        System.out.println("In m3...");
        m3();
        System.out.println("Back to m3...");
    }
    public static void main(String[] args) {
        System.out.println("In main...");
        m3();
        System.out.println("Back to main...");
    }
}
