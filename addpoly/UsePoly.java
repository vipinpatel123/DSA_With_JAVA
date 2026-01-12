package dsacode.addpoly;

public class UsePoly {

    public static void main(String[] args) {
        Poly first=new Poly();
        Poly sec=new Poly();
        Poly third=new Poly();
        first.append(2,2);
        first.append(9,4);
        first.append(3,5);
        first.append(2,7);
        first.show();
        sec.append(10,1);
        sec.append(4,3);
        sec.append(2,4);
        sec.append(9,6);
        sec.append(5,7);
        System.out.println();
        sec.show();
        third.add(first,sec);
        System.out.println();
        third.show();



    }
}
