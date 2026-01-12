package dsa.expressionex2;

import java.util.Scanner;

public class UseEvaluatePrefix {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        System.out.println("Enter a valid prefix:");
        String postfix=kb.next();
        EvaluatePrefix obj=new EvaluatePrefix(postfix);
        float ans;
        ans=obj.evaluate();
        System.out.println("Result:"+ans);
    }
}
