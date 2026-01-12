package dsa.tbt;

public class TBT {
    private Node root;
    public TBT(){
        root=null;
    }
    public void append(int data){
        // Add the new nmode in TBT by properly setting its threaed
    }
    public Node getLeftMost(Node p){
        if(p==null){
            return null;
        }
        while(p.getLeft()!=null){
            p=p.getLeft();
        }
        return p;
    }
    public void inorder(){
        Node temp=getLeftMost(root);
        while(temp!=null){
            System.out.println(temp.getData());
            if(temp.getThread()==1){
                temp=temp.getRight();
            }else{
                temp=getLeftMost(temp.getRight());
            }
        }
    }
}
