import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * Determines whether an adjacency matrix represents a weakly connected graph.
 * A graph is WEAKLY CONNECTED if every node is reachable from every other
 * node when direction is ignored.
 * An edge exists between u and v (undirected) if matrix[u][v] == 1
 * OR matrix[v][u] == 1.
 */
public class weaklyConnected {
    static Set<Integer> bfs(int[][] matrix, int start) {
        int n = matrix.length;
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        visited.add(start);
        queue.add(start);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor = 0; neighbor < n; neighbor++) {
                // Treat edges as undirected: check both directions
                if (!visited.contains(neighbor) &&
                        (matrix[node][neighbor] == 1 || matrix[neighbor][node] == 1)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return visited;
    }
    /**
     * Returns true if adjacency matrix is weakly connected.
     */
    static boolean isWeaklyConnected(int[][] matrix) {
        int n = matrix.length;
        if (n == 0) {
            return true;   // empty graph: vacuously connected
        }
        if (n == 1) {
            return true;   // single node: trivially connected
        }
        // BFS from node 0 on the undirected version
        Set<Integer> visited = bfs(matrix, 0);
        // Weakly connected ⟺ every node was visited
        return visited.size() == n;
    }
}