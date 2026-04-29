/**
 * Finds and prints every cycle of length 4 in a directed weighted graph.
 * Uses 4 nested loops over all node combinations, checking that:
 * 1. All four nodes are distinct
 * 2. Edges exist for each step: a→b, b→c, c→d, d→a
 *
 * The graph is represented as a weight matrix where:
 *   matrix[i][j] > 0  means there is a directed edge from i to j with that weight
 *   matrix[i][j] == 0 means no edge exists
 */
public class everyPath {
    static void findCycles(int[][] matrix) {
        int n = matrix.length;
        boolean found = false;
        for (int a = 0; a < n; a++) {
            for (int b = 0; b < n; b++) {
                if (b == a) {
                    continue;
                }
                if (matrix[a][b] == 0) {
                    continue;          // no edge a→b
                }
                for (int c = 0; c < n; c++) {
                    if (c == a || c == b) {
                        continue;
                    }
                    if (matrix[b][c] == 0) {
                        continue;      // no edge b→c
                    }
                    for (int d = 0; d < n; d++) {
                        if (d == a || d == b || d == c) {
                            continue;
                        }
                        if (matrix[c][d] == 0) {
                            continue;  // no edge c→d
                        }
                        if (matrix[d][a] == 0) {
                            continue;  // no edge d→a
                        }
                        // All four nodes distinct, all four edges exist
                        System.out.printf("%d → %d → %d → %d → %d%n", a, b, c, d, a);
                        found = true;
                    }
                }
            }
        }
        if (!found) {
            System.out.println("No cycles of length 4 found.");
        }
    }
}
