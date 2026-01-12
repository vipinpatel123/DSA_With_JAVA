package dsa.graphexamples;

import java.util.Scanner;

public class AdjacencyMatrix {
    public static void main(String[] args) {
        int adjMat[][]=new int[4][4];
        Scanner kb=new Scanner(System.in);
        for(int i=0;i<adjMat.length;i++){
            for(int j=0;j<adjMat[i].length;j++){
                System.out.println("Is there a path from v["+(i+1)+"] to v["+(j+1)+"]" +
                        "Y/N ?");
                char ch=kb.next().charAt(0);
                adjMat[i][j]=(ch=='y')?1:0;
            }
        }
        for(int []x:adjMat){
            for(int y:x){
                System.out.print(y+" ");
            }
            System.out.println();
        }

    }
}
