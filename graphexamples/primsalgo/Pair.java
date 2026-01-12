package dsacode.graphexamples.primsalgo;

public class Pair implements Comparable<Pair>{
    private int dest;
    private int weight;

    public Pair(int dest, int weight) {
        this.dest = dest;
        this.weight = weight;
    }

    public int getDest() {
        return dest;
    }

    public void setDest(int dest) {
        this.dest = dest;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public int compareTo(Pair o) {
        return this.weight-o.weight;
    }

    @Override
    public String toString() {
        return "Pair{" +
                "dest=" + dest +
                ", weight=" + weight +
                '}';
    }
}
