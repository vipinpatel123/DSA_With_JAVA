package dsa.graphexamples.shortestpath;
import java.util.Scanner;
public class WarshallsAlgo {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        int row,col;
        System.out.println("Enter number of vertices:");
        row=kb.nextInt();
        col=row;
        int wMat[][]=new int[row][col];
        int sp[][]=new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.println("Enter weight from v["+(i+1)+"]["+(j+1)+"] or 0 if no path");
                wMat[i][j]=kb.nextInt();
            }
        }
        warshall(wMat,sp);
        System.out.println("shortest path matrix is");
        for(int []x:sp){
            for(int y:x){
                System.out.print(y+" ");
            }
            System.out.println();
        }

    }
    public static void warshall(int wMat[][],int sp[][]){
          int INFINITY=100000;
          for(int i=0;i<wMat.length;i++){
              for(int j=0;j<wMat[i].length;j++){
                  if(wMat[i][j]!=0)
                      sp[i][j]=wMat[i][j];
                  else
                      sp[i][j]=INFINITY;
              }
          }
          for(int k=0;k< sp.length;k++){
              for(int i=0;i<sp.length;i++){
                  for(int j=0;j<sp[i].length;j++){
                      sp[i][j]=Math.min(sp[i][j],sp[i][k]+sp[k][j]);
                  }
              }
          }
    }

}
