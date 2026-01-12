package dsacode.graphexamples.primsalgo;

public class UseGraph {
    public static void main(String[] args) {
        Graph graph=new Graph(3);
        graph.add(0,new Edge(0,1,1));
        graph.add(0,new Edge(0,2,3));

        graph.add(1,new Edge(1,0,1));
        graph.add(1,new Edge(1,2,2));

        graph.add(2,new Edge(2,1,2));
        graph.add(2,new Edge(2,0,3));
        //graph.bfs(0);
        graph.prims(0);

    }
}
