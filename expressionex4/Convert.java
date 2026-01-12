package dsa.expressionex4;

import java.util.Stack;

public class Convert {
    private String infix;
    private String prefix;

    public Convert(String infix){
        this.infix=infix;
        prefix="";
    }
    public void show(){
        System.out.println("Infix:"+infix);
        System.out.println("Prefix:"+prefix);
    }
    public void convertToPrefix(){
        Stack<Character> myStack=new Stack<>();
       for(int i=infix.length()-1;i>=0;i--){
           char ch=infix.charAt(i);
           if(Character.isLetterOrDigit(ch)){
               prefix+=ch;
           }else{
                   while(myStack.empty()==false){
                       if(precedence(ch)>=precedence(myStack.peek()))
                           break;
                       else{
                           prefix+=myStack.pop();
                       }

                   }
                   myStack.push(ch);
           }
       }
       while(myStack.empty()==false){
          prefix+=myStack.pop();
       }
       StringBuffer sb=new StringBuffer(prefix);
       sb.reverse();
       prefix=sb.toString();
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
