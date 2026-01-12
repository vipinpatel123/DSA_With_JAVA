package dsacode.stackproblems4;

import java.util.Stack;

public class Convert {
    private String infix;
    private String postfix;

    public Convert(String infix) {
        this.infix = infix;
        this.postfix="";
    }
    public void convertInfixToPostfix(){
        Stack<Character>st=new Stack<>();
        for(int i=0;i<infix.length();i++){
            char ch=infix.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                postfix+=ch;
            }else{
                while(st.empty()==false){
                    if(precedence(ch)>precedence(st.peek()))
                       break;
                    postfix+=st.pop();
                }
                st.push(ch);

            }
        }
        while(st.empty()==false){
            postfix+=st.pop();
        }
    }
    public int precedence(char op){
        if(op=='$')
            return 3;
        else if(op=='%'||op=='/'||op=='*')
            return 2;
        else if(op=='+'||op=='-')
            return 1;
        else
            return 0;
    }
    public void show(){
        System.out.println("infix:"+infix);
        System.out.println("postfix:"+postfix);
    }
}