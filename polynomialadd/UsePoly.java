package dsa.polynomialadd;

public class UsePoly {
    public static void main(String[] args) {
        Poly p1=new Poly();
        p1.append(4,1);
        p1.append(2,3);
        p1.append(4,6);
        p1.append(3,7);
        Poly p2=new Poly();
        p2.append(3,2);
        p2.append(5,3);
        p2.append(8,4);
        p2.append(9,7);
        System.out.println("First polynomial:");
        p1.show();
        System.out.println("Sec polynomial:");
        p2.show();
        Poly p3=new Poly();
        p3.add(p1,p2);
        System.out.println("Addition is");
        p3.show();
    }
}
