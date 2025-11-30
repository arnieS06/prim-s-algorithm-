import java.util.Comparator;

public class KeyNode implements Comparable<KeyNode> {
    public int vertex;
    public int key;

    public KeyNode(int vertex, int key) {
        this.vertex = vertex;
        this.key = key;
    }

    public int compareTo(KeyNode other) {
        return Integer.compare(this.key, other.key);
    }
}