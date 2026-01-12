package dsacode.graphexamples.primsalgo;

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
                    q.add(e.getDest());
                }
            }
        }
    }
    public void prims(int s){
        boolean[]visited=new boolean[adjList.length];
        PriorityQueue<Pair>queue=new PriorityQueue<>();
        queue.add(new Pair(0,0));
        int sum=0;
        while(!queue.isEmpty()){
            Pair p=queue.remove();
            //System.out.println("pair:"+p);
            if(visited[p.getDest()]==false){
                System.out.println(p.getDest());
                sum+=p.getWeight();
                visited[p.getDest()]=true;
                List<Edge>edgeList=adjList[p.getDest()];
                for(Edge e:edgeList){
                    Pair pr=new Pair(e.getDest(),e.getWeight());
                    queue.add(pr);
                }
            }
        }
        System.out.println("Cost of spanning tree:"+sum);
    }
}
