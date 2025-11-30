import java.util.ArrayList;
import java.util.List;

public class Network {
    public final int superNode = 50; // using this fake node with 0 weight and connected to every station
    public int totalNodes;
    public int[] fieldStations = {7, 14, 25, 28, 40};
    public List<List<Edge>> adj;

    public Network(int maxNodeID) {
        this.totalNodes = maxNodeID + 2; // +1 because graph is 0 index, another +1 because of dummy node
        this.adj = new ArrayList<>(totalNodes);

        for (int i = 0; i < totalNodes; i++) {
            adj.add(new ArrayList<>());
        }

        addZeroWeightEdges();
        buildGraph();
    }

    private void addEdge(int u, int v, int weight) {
        //bidirectional, connects u -> v, v -> u
        adj.get(u).add(new Edge(v, weight));
        adj.get(v).add(new Edge(u, weight));
    }

    private void addZeroWeightEdges() {
        for (int station : fieldStations) {
            addEdge(superNode, station, 0);
            addEdge(station, superNode, 0);
        }
        System.out.println("super node (50) connected to field stations: " + java.util.Arrays.toString(fieldStations));
    }

    private void buildGraph() {
        System.out.println("creating graph right now");
        addEdge(1, 4, 25);
        addEdge(1, 0, 33);
        addEdge(0, 2, 30);
        addEdge(2, 10, 35);
        addEdge(10, 13, 28);
        addEdge(1, 5, 13);
        addEdge(1, 6, 18);
        addEdge(0, 6, 17);
        addEdge(0, 9, 25);
        addEdge(2, 9, 20);
        addEdge(2, 3, 15);
        addEdge(2, 12, 27);
        addEdge(10, 12, 22);
        addEdge(13, 15, 28);
        addEdge(4, 5, 20);
        addEdge(5, 6, 20);
        addEdge(6, 9, 21);
        addEdge(9, 3, 31);
        addEdge(3, 12, 23);
        addEdge(12, 15, 30);
        addEdge(4, 16, 40);
        addEdge(4, 7, 31);
        addEdge(5, 7, 15);
        addEdge(5, 8, 30);
        addEdge(6, 8, 25);
        addEdge(9, 8, 16);
        addEdge(8, 3, 15);
        addEdge(3, 14, 15);
        addEdge(12, 14, 22);
        addEdge(14, 15, 36);
        addEdge(13, 20, 40);
        addEdge(7, 16, 25);
        addEdge(7, 8, 35);
        addEdge(16, 17, 30);
        addEdge(7, 17, 20);
        addEdge(7, 32, 30);
        addEdge(17, 32, 15);
        addEdge(8, 32, 32);
        addEdge(32, 21, 26);
        addEdge(8, 21, 35);
        addEdge(3, 21, 20);
        addEdge(21, 14, 16);
        addEdge(21, 19, 30);
        addEdge(14, 19, 23);
        addEdge(14, 20, 35);
        addEdge(19, 20, 30);
        addEdge(15, 20, 25);
        addEdge(16, 27, 50);
        addEdge(16, 22, 35);
        addEdge(17, 22, 28);
        addEdge(17, 28, 38);
        addEdge(17, 23, 25);
        addEdge(22, 28, 30);
        addEdge(22, 27, 35);
        addEdge(32, 23, 30);
        addEdge(23, 18, 30);
        addEdge(32, 18, 15);
        addEdge(23, 28, 18);
        addEdge(21, 18, 20);
        addEdge(23, 29, 32);
        addEdge(18, 29, 40);
        addEdge(21, 24, 45);
        addEdge(18, 24, 30);
        addEdge(24, 29, 15);
        addEdge(29, 30, 35);
        addEdge(24, 25, 25);
        addEdge(19, 24, 35);
        addEdge(19, 25, 25);
        addEdge(25, 30, 30);
        addEdge(19, 26, 40);
        addEdge(25, 26, 30);
        addEdge(20, 26, 30);
        addEdge(25, 31, 21);
        addEdge(26, 31, 20);
        addEdge(28, 29, 42);
        addEdge(27, 28, 43);
        addEdge(25, 37, 50);
        addEdge(27, 42, 26);
        addEdge(27, 34, 25);
        addEdge(28, 34, 30);
        addEdge(34, 42, 20);
        addEdge(42, 44, 24);
        addEdge(42, 47, 36);
        addEdge(42, 43, 34);
        addEdge(34, 43, 37);
        addEdge(28, 35, 25);
        addEdge(34, 35, 33);
        addEdge(34, 41, 25);
        addEdge(41, 35, 30);
        addEdge(41, 43, 14);
        addEdge(41, 45, 23);
        addEdge(29, 35, 30);
        addEdge(35, 40, 35);
        addEdge(41, 40, 27);
        addEdge(44, 47, 26);
        addEdge(43, 47, 15);
        addEdge(43, 45, 30);
        addEdge(43, 11, 35);
        addEdge(47, 11, 33);
        addEdge(45, 11, 21);
        addEdge(40, 45, 20);
        addEdge(11, 48, 44);
        addEdge(35, 36, 43);
        addEdge(29, 36, 37);
        addEdge(30, 36, 33);
        addEdge(30, 37, 30);
        addEdge(26, 38, 55);
        addEdge(31, 38, 40);
        addEdge(31, 37, 35);
        addEdge(36, 37, 28);
        addEdge(36, 40, 30);
        addEdge(36, 39, 25);
        addEdge(40, 39, 40);
        addEdge(45, 46, 30);
        addEdge(45, 48, 33);
        addEdge(40, 46, 28);
        addEdge(39, 46, 20);
        addEdge(46, 48, 15);
        addEdge(37, 39, 30);
        addEdge(39, 33, 25);
        addEdge(46, 33, 30);
        addEdge(46, 49, 35);
        addEdge(48, 49, 32);
        addEdge(37, 33, 35);
        addEdge(37, 38, 25);
        addEdge(33, 38, 25);
        addEdge(33, 49, 20);
        addEdge(38, 49, 45);

        System.out.println("graph edges have been built, ready to find mst");
    }

}
