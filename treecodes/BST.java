package dsacode.treecodes;

import java.util.Stack;

public class BST {
    private Node root;

    public void append(int x){
        Node p=new Node(x);
        if(root==null){
            root=p;
            return;
        }
        Node temp=root;
        Node prev=null;
        while(temp!=null){
            prev=temp;
            if(p.getData()<temp.getData())
                temp=temp.getLeft();
            else
                temp=temp.getRight();
        }
        if(p.getData()< prev.getData()){
            prev.setLeft(p);
        }else{
            prev.setRight(p);
        }

    }
    public void preorder(){
        Stack <Node>st=new Stack<>();
        Node temp;
        if(root==null){
            System.out.println("Tree is empty");
            return;
        }
        temp=root;
        while(true){
            System.out.println(temp.getData());
            if(temp.getRight()!=null){
                st.push(temp.getRight());
            }
            temp=temp.getLeft();
            if(temp==null){
                if(st.isEmpty())
                    break;
                temp=st.pop();
            }
        }
    }
    public void inorder() {
        Stack<Node> st = new Stack<>();
        Node temp;
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        temp = root;
        while (temp != null || st.empty() == false) {
            while (temp != null) {
                st.push(temp);
                temp = temp.getLeft();
            }

                temp = st.pop();
                System.out.println(temp.getData());
                temp = temp.getRight();
            }
        }

        public void postorder () {
            Stack<Node> st = new Stack<>();
            Node temp;
            if (root == null) {
                System.out.println("Tree is empty");
                return;
            }
            temp = root;
            while(temp != null || st.empty() == false){
                while(temp!=null) {
                    st.push(temp);
                    if (temp.getRight() != null) {
                        temp.getRight().setFlag(false);
                        st.push(temp.getRight());
                    }
                    temp = temp.getLeft();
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
        public Node [] search(int x){
        Node []arr=new Node[2];
        Node par=null,temp=null;
        temp=root;
        while(temp!=null){
            if(temp.getData()==x){
                arr[0]=par;
                arr[1]=temp;
                return arr;
            }
            par=temp;
            if(x>temp.getData()){
                temp=temp.getRight();
            }else{
                temp=temp.getLeft();
            }
        }
        return null;
        }
        public boolean deleteNode(int x){
            if(root==null){
                System.out.println("Tree is empty");
                return false;
            }
            Node[]result=search(x);
            if(result==null){
                System.out.println("Node not found!");
                return false;
            }
            Node succ=null;
            Node par=result[0];
            Node child=result[1];
            if(child.getLeft()!=null && child.getRight()!=null){
                succ=child.getRight();
                par=child;
                while(succ.getLeft()!=null){
                    par=succ;
                    succ=succ.getLeft();
                }
                child.setData(succ.getData());
                child=succ;
            }
            if(child.getLeft()==null && child.getRight()==null){
                if(par==null)
                    root=null;
                else if(child==par.getLeft())
                    par.setLeft(null);
                else
                    par.setRight(null);
            }
            else if(child.getLeft()!=null && child.getRight()==null){
               if(par==null)
                   root=child.getLeft();
                else if(child==par.getLeft()){
                    par.setLeft(child.getLeft());
                }else{
                    par.setRight(child.getLeft());
                }
            }
            else if(child.getRight()!=null && child.getLeft()==null){
                if(par==null)
                    root=child.getRight();
                else if(child==par.getLeft()){
                    par.setLeft(child.getRight());
                }else{
                    par.setRight(child.getRight());
                }
            }
            return true;
        }
    }
