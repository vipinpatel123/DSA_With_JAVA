package dsacode.graphexamples.adjlist;

public class Edge {
    private int s;
    private int d;
    private int weight;

    public Edge(int s, int d, int weight) {
        this.s = s;
        this.d = d;
        this.weight = weight;
    }

    public int getS() {
        return s;
    }

    public void setS(int s) {
        this.s = s;
    }

    public int getD() {
        return d;
    }

    public void setD(int d) {
        this.d = d;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}
