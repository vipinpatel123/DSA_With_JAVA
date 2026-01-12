package dsa.expressionex5;

import java.util.Stack;

public class Convert {
    private String infix;
    private String postfix;

    public Convert(String infix){
        this.infix=infix;
        postfix="";
    }
    public void show(){
        System.out.println("Infix:"+infix);
        System.out.println("Postfix:"+postfix);
    }
    public void convertToPostfix(){
        Stack<Character> myStack=new Stack<>();
       for(int i=0;i<infix.length();i++){
           char ch=infix.charAt(i);
           if(Character.isLetterOrDigit(ch)){
               postfix+=ch;
           }else{
                    if(ch=='(')
                        myStack.push(ch);
                    else if(ch==')'){
                        while(myStack.peek()!='('){
                            postfix+=myStack.pop();
                        }
                        myStack.pop();
                    }
                    else {
                        while (myStack.empty() == false) {
                                if(myStack.peek()=='(')
                                    break;
                            if (precedence(ch) > precedence(myStack.peek()))
                                break;
                            else {
                                postfix += myStack.pop();
                            }

                        }
                        myStack.push(ch);
                    }
           }
       }
       while(myStack.empty()==false){
           postfix+=myStack.pop();
       }
    }

    public int precedence(char op){
        switch(op){
            case '$':
                    return 3;
            case '%': case '/': case '*':
                    return 2;
            case '+': case '-':
                return 1;
            default:
                return 0;

        }
    }
}
