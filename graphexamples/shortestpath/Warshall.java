package dsacode.graphexamples.shortestpath;

import java.util.Scanner;

public class Warshall {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        int v;
        System.out.println("How many vertices ?");
        v=kb.nextInt();
        int [][]w=new int[v][v];
        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                System.out.print("Is there a path from v["+(i+1)+"]["+(j+1)+"]:(yes-enter weight,no-0):");
                w[i][j]=kb.nextInt();

            }
        }
        int [][]m=new int[v][v];
        warshallAlgo(w,m);
        System.out.println("Shortest path matrix is ");
        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                System.out.print(m[i][j]+" ");
            }
            System.out.println();
        }

    }
    public static void warshallAlgo(int[][]w,int[][]m){
       int INFINITY=100000;
       for(int i=0;i<w.length;i++){
           for(int j=0;j<w[i].length;j++){
               m[i][j]=w[i][j]!=0?w[i][j]:INFINITY;
           }
       }
       for(int k=0;k<m.length;k++){
           for(int i=0;i<m.length;i++){
               for(int j=0;j<m[i].length;j++){
                   if(m[i][j]>m[i][k]+m[k][j]){
                       m[i][j]=m[i][k]+m[k][j];
                   }
               }
           }
       }
    }
}
