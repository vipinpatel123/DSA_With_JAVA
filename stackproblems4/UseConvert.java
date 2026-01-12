package dsacode.stackproblems4;

import java.util.Scanner;

public class UseConvert {
    public static void main(String[] args) {
        String infix;
        Scanner kb=new Scanner(System.in);
        System.out.println("Enter a valid infix");
        infix=kb.next();
        Convert obj=new Convert(infix);
        obj.convertInfixToPostfix();
        obj.show();
    }
}
