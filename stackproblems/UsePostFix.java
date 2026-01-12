package dsacode.stackproblems;

import java.util.Scanner;

public class UsePostFix {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        System.out.println("Enter a valid postfix expression");
        String postfix=kb.next();
        PostFix obj=new PostFix(postfix);
        double ans;
        ans=obj.evaluate();
        System.out.println("Result:"+ans);

    }
}
