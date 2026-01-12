package dsa.expressionex1;

import java.util.Scanner;

public class UseEvaluatePostfix {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        System.out.println("Enter a valid postfix:");
        String postfix=kb.next();
        EvaluatePostfix obj=new EvaluatePostfix(postfix);
        float ans;
        ans=obj.evaluate();
        System.out.println("Result:"+ans);
    }
}
