/**
 * Takes a String encoding a circular binary tree array of n vertices.
 * Each vertex at index i has two outgoing edges:
 *   - to vertex at index (2*i + 1) % n
 *   - to vertex at index (2*i + 2) % n
 * Outputs the adjacency matrix representation of the graph.
 */
public class drawGraph {
    static final String input = "ANT CUN BOG AMA DC TOL SAN";
    public static void printMatrix(String input) {
        if (input.isEmpty()) {
            System.out.println("Empty input – nothing to print.");
            return;
        }
        String[] vertices = input.split("\\s+");  //split at whitespace
        int n = vertices.length;
        // Build edges: i -> (2i+1)%n  and  i -> (2i+2)%n
        int[][] edges = new int[n][2];
        for (int i = 0; i < n; i++) {
            edges[i][0] = (2 * i + 1) % n;
            edges[i][1] = (2 * i + 2) % n;
        }
        // Build and print adjacency matrix
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            matrix[i][edges[i][0]] = 1;
            matrix[i][edges[i][1]] = 1;
        }
        // Header row formatting
        System.out.printf("%-8s", "");
        for (String v : vertices) {
            System.out.printf("%-8s", v);
        }
        System.out.println();
        // Matrix rows formatting
        for (int i = 0; i < n; i++) {
            System.out.printf("%-8s", vertices[i]);
            for (int j = 0; j < n; j++) {
                System.out.printf("%-8d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
