package dsa.bst.examples;

import java.util.NoSuchElementException;
import java.util.Stack;

public class BST {
    private Node root;

    public BST() {
        root=null;
    }
    public void append(int x){
        Node p=new Node(x);
        if(root==null){
            root=p;
            return;
        }
        Node temp,prev=null;
        temp=root;
        while(temp!=null){
            prev=temp;
            if(temp.getData()<x){
                temp=temp.getRight();
            }else{
                temp=temp.getLeft();
            }
        }
        if(prev.getData()<x)
            prev.setRight(p);
        else
            prev.setLeft(p);
    }
    public void preorder(){
        if(root==null){
            System.out.println("Empty tree");
            return;
        }
        Stack <Node> st=new Stack<>();
        Node temp=root;
        st.push(temp);
        while(st.isEmpty()==false){
           temp=st.pop();
           while(temp!=null){
               System.out.println(temp.getData());
               if(temp.getRight()!=null){
                   st.push(temp.getRight());
               }
               temp=temp.getLeft();
           }
        }
    }
    public void preorder2(){
        if(root==null){
            System.out.println("Empty tree");
            return;
        }
        Stack <Node> st=new Stack<>();
        Node temp=root;
        st.push(temp);
        while(st.isEmpty()==false){
            temp=st.pop();
            System.out.println(temp.getData());
                if(temp.getRight()!=null){
                    st.push(temp.getRight());
                }
            if(temp.getLeft()!=null){
                st.push(temp.getLeft());
            }

            }

    }
    public void inorder(){
        if(root==null){
            System.out.println("Empty tree");
            return;
        }
        Stack <Node> st=new Stack<>();
        Node temp=root;
        while(temp!=null || !st.isEmpty()){
            while(temp!=null){
                st.push(temp);
                temp=temp.getLeft();
            }
            temp=st.pop();
            System.out.println(temp.getData());
            temp=temp.getRight();
        }
    }
    public void postorder(){
        if(root==null){
            System.out.println("Empty tree");
            return;
        }
        Stack <Node> st=new Stack<>();
        Node temp=root;
        while(temp!=null || !st.isEmpty()){
            while(temp!=null){
                temp.setFlag(true);
                st.push(temp);
                if(temp.getRight()!=null){
                    temp.getRight().setFlag(false);
                    st.push(temp.getRight());
                }
                temp=temp.getLeft();
            }
            temp=st.pop();
            if(temp.isFlag()==true){
                System.out.println(temp.getData());
                temp=null;
            }else{
                temp.setFlag(true);
            }
        }
    }
    public void delNode(int x){
        if(root==null){
            System.out.println("Node not found");
            return;
        }
        Node[]arr=searchNode(x);
        if(arr==null){
            throw new NoSuchElementException("Node not found!");
        }
      Node child=arr[1];
        Node par=arr[0];
        if(child.getLeft()!=null && child.getRight()!=null){
            Node succ=child.getRight();
            par=child;
            while(succ.getLeft()!=null){
                par=succ;
                succ=succ.getLeft();
            }
            child.setData(succ.getData());
            child=succ;

        }
        if(child.getLeft()==null && child.getRight()==null){
            if(par==null){
                root=null;
            }
           else if(child==par.getLeft()){
                par.setLeft(null);
            }else{
                par.setRight(null);
            }
        }
        else if(child.getLeft()!=null){
            if(par==null){
                root=child.getLeft();
            }
            else if(child==par.getLeft()){
                par.setLeft(child.getLeft());
            }else{
                par.setRight(child.getLeft());
            }
        }
        else if(child.getRight()!=null){
            if(par==null){
                root=child.getRight();
            }
           else if(child==par.getLeft()){
                par.setLeft(child.getRight());
            }else{
                par.setRight(child.getRight());
            }
        }
    }
    public Node[ ] searchNode(int x){
        Node []arr=new Node[2];
        Node current=root,par=null;
        while(current!=null){
            if(current.getData()==x){
                arr[0]=par;
                arr[1]=current;
                return arr;
            }
            par=current;
            if(x>current.getData()){
                current=current.getRight();
            }else
                current=current.getLeft();
        }
        return null;
    }
}
