package dsacode.dynamicstack;

public class UseStack {
    public static void main(String[] args) {
        Stack s=new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Popped:"+s.pop());
        System.out.println("Popped:"+s.pop());
        System.out.println("Popped:"+s.pop());
        System.out.println("Popped:"+s.pop());


    }
}
