import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class PrimMST {
    private Network graph;
    private int totalNodes;

    public PrimMST(Network graph) {
        this.graph = graph;
        this.totalNodes = graph.totalNodes;
    }

    public double findMinimumSpanningTree() {
        int[] key = new int[totalNodes];
        int[] parent = new int[totalNodes];
        boolean[] inMST = new boolean[totalNodes];
        PriorityQueue<KeyNode> pq = new PriorityQueue<>();
        final int Infinity = 9999999;

        Arrays.fill(key, Infinity);
        Arrays.fill(parent, -1);

        key[graph.superNode] = 0;
        pq.add(new KeyNode(graph.superNode, 0));

        while (!pq.isEmpty()) {
            KeyNode minNode = pq.poll();
            int u = minNode.vertex;

            if (inMST[u]) {
                continue;
            }
            inMST[u] = true;

            for (Edge edge : graph.adj.get(u)) {
                int v = edge.getDestination();
                int weight = edge.getWeight();

                if (!inMST[v] && weight < key[v]) {
                    key[v] = weight;
                    parent[v] = u;
                    pq.add(new KeyNode(v, key[v]));
                }
            }
        }

        double totalCost = 0;
        System.out.println("\n");
        System.out.println("FINAL cable layout:");
        System.out.println("--------------------------------------");

        for (int v = 0; v < graph.superNode; v++) {

            int u = parent[v];

            if (u != -1) {
                int cost = key[v];

                if (u != graph.superNode) {
                    int nodeA = Math.min(u, v);
                    int nodeB = Math.max(u, v);

                    System.out.printf("cable edge: (%2d, %2d) , distance: %d\n", nodeA, nodeB, cost);
                    totalCost += cost;
                }
            }
        }

        System.out.println("--------------------------------------");
        System.out.printf("total cable length used: %.2f\n", totalCost);
        System.out.println("all vertices hit.");
        return totalCost;
    }
}