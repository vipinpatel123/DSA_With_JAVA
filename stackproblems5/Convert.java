package dsacode.stackproblems5;

import java.util.Stack;

public class Convert {
    private String infix;
    private String prefix;

    public Convert(String infix) {
        this.infix = infix;
        this.prefix ="";
    }
    public void convertInfixToPrefix(){
        Stack<Character>st=new Stack<>();
        for(int i=infix.length()-1;i>=0;i--){
            char ch=infix.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                prefix +=ch;
            }else{
                while(st.empty()==false){
                    if(precedence(ch)>=precedence(st.peek()))
                       break;
                    prefix +=st.pop();
                }
                st.push(ch);

            }
        }
        while(st.empty()==false){
            prefix +=st.pop();
        }
        StringBuffer sb=new StringBuffer(prefix);
        prefix=sb.reverse().toString();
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
        System.out.println("prefix:"+ prefix);
    }
}