package dsacode.graphexamples;

import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        int v;
        System.out.println("How many vertices ?");
        v=kb.nextInt();
        int [][]adj=new int[v][v];
        for(int i=0;i<adj.length;i++){
            for(int j=0;j<adj[i].length;j++){
                System.out.println("Is there a path from V["+(i+1)+"] to V["+(j+1)+"], yes-y,no-n");
                char ch=kb.next().charAt(0);
                if(ch=='y')
                    adj[i][j]=1;
            }
        }
        System.out.println("Adjacency matrix is ");
        for(int i=0;i<adj.length;i++){
            for(int j=0;j<adj[i].length;j++){
                System.out.print(adj[i][j]+" ");
            }
            System.out.println();
        }
    }
}
