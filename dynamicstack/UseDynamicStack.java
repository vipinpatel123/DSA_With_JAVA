package dsa.dynamicstack;

public class UseDynamicStack {
    public static void main(String[] args) {
        DynamicStack obj=new DynamicStack();
        obj.push(10);
        obj.push(20);
        obj.push(30);
        obj.push(40);
        obj.push(50);
        for(int i=1;i<=6;i++){
            System.out.println("Popped:"+obj.pop());
        }
    }
}
