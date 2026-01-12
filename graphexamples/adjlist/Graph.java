package dsacode.graphexamples.adjlist;

import java.util.*;

public class Graph {
    private List<Edge>[]adjList;
    public Graph(int size){
        adjList=new ArrayList[size];
        for(int i=0;i<size;i++){
            adjList[i]=new ArrayList<Edge>();
        }
    }
    public void add(int index,Edge e){
        adjList[index].add(e);
    }
    public void bfs(int v){
        boolean [] visited=new boolean[adjList.length];
        Queue<Integer> q=new LinkedList<>();
        q.add(v);
        while(q.isEmpty()==false){
            int x=q.remove();
            if(visited[x]==false){
                System.out.println(x);
                visited[x]=true;
                List<Edge>adjacentNodes=adjList[x];
                for(Edge e:adjacentNodes){
                    q.add(e.getD());
                }
            }
        }
    }
    public void dfs(int v){
        boolean [] visited=new boolean[adjList.length];
        Stack<Integer> s=new Stack<>();
        s.push(v);
        while(s.isEmpty()==false){
            int x=s.pop();
            if(visited[x]==false){
                System.out.println(x);
                visited[x]=true;
                List<Edge>adjacentNodes=adjList[x];
                for(Edge e:adjacentNodes){
                    s.push(e.getD());
                }
            }
        }
    }
}
