package dsa.expressionex1;

import java.util.Stack;

public class EvaluatePostfix {
    private String postfix;

    public EvaluatePostfix(String postfix) {
        this.postfix = postfix;
    }
    public float calculate(float op1,float op2,char op){
            switch(op){
                case '+':
                            return op1+op2;
                case '-':
                            return op1-op2;
                case '*':
                    return op1*op2;
                case '/':
                    return op1/op2;
                case '%':
                    return op1%op2;
                case '$':
                    return (float)Math.pow(op1,op2);
                default:
                    return 0.0f;

            }
    }
    public float evaluate(){
        Stack<Float> myStack=new Stack<>();
        for(int i=0;i<postfix.length();i++){
            char ch=postfix.charAt(i);
            if(Character.isDigit(ch)){

                myStack.push((float)ch-48);
            }else{
                if(myStack.size()<2){
                    throw new RuntimeException("Invalid Postfix");
                }
                float op2=myStack.pop();
                float op1=myStack.pop();
                float res=calculate(op1,op2,ch);
                myStack.push(res);
            }

        }
        return myStack.pop();
    }

}
