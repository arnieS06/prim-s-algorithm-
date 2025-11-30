public class Main {
    public static void main(String[] args) {
        // max node 49 because nodes go from 0 - 49
        int maxNodeID = 49;
        Network utilityNetwork = new Network(maxNodeID);
        PrimMST mstFinder = new PrimMST(utilityNetwork);

        double minCableLength = mstFinder.findMinimumSpanningTree();
        System.out.println("\nMST found, min cable length: " + minCableLength + " meters");
    }
}


/*

PROGRAM OUTPUT:

super node (50) connected to field stations: [7, 14, 25, 28, 40]
creating graph right now
graph edges have been built, ready to find mst


FINAL cable layout:
--------------------------------------
cable edge: ( 0,  6) , distance: 17
cable edge: ( 1,  5) , distance: 13
cable edge: ( 2,  3) , distance: 15
cable edge: ( 3, 14) , distance: 15
cable edge: ( 4,  5) , distance: 20
cable edge: ( 5,  7) , distance: 15
cable edge: ( 1,  6) , distance: 18
cable edge: ( 3,  8) , distance: 15
cable edge: ( 8,  9) , distance: 16
cable edge: (10, 12) , distance: 22
cable edge: (11, 45) , distance: 21
cable edge: (12, 14) , distance: 22
cable edge: (10, 13) , distance: 28
cable edge: (13, 15) , distance: 28
cable edge: ( 7, 16) , distance: 25
cable edge: ( 7, 17) , distance: 20
cable edge: (18, 32) , distance: 15
cable edge: (14, 19) , distance: 23
cable edge: (15, 20) , distance: 25
cable edge: (14, 21) , distance: 16
cable edge: (17, 22) , distance: 28
cable edge: (23, 28) , distance: 18
cable edge: (24, 25) , distance: 25
cable edge: (26, 31) , distance: 20
cable edge: (27, 34) , distance: 25
cable edge: (24, 29) , distance: 15
cable edge: (25, 30) , distance: 30
cable edge: (25, 31) , distance: 21
cable edge: (17, 32) , distance: 15
cable edge: (33, 39) , distance: 25
cable edge: (34, 41) , distance: 25
cable edge: (28, 35) , distance: 25
cable edge: (36, 39) , distance: 25
cable edge: (37, 38) , distance: 25
cable edge: (33, 38) , distance: 25
cable edge: (39, 46) , distance: 20
cable edge: (41, 45) , distance: 23
cable edge: (34, 42) , distance: 20
cable edge: (41, 43) , distance: 14
cable edge: (42, 44) , distance: 24
cable edge: (40, 45) , distance: 20
cable edge: (40, 46) , distance: 28
cable edge: (43, 47) , distance: 15
cable edge: (46, 48) , distance: 15
cable edge: (33, 49) , distance: 20
--------------------------------------
total cable length used: 935.00
all vertices hit.

MST found, min cable length: 935.0 meters

Process finished with exit code 0
 */