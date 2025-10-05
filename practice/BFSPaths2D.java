import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class BFSPaths2D {
    static int dir8[][] = { { 0, 1 }, { 0, -1 }, { -1, 0 }, { 1, 0 }, { 1, 1 }, { -1, 1 }, { 1, -1 }, { -1, -1 } };
    static int dir4[][] = { { 0, 1 }, { 0, -1 }, { -1, 0 }, { 1, 0 } };

    public static void main(String args[]) {
        int matrix[][] = new int[][] { { 0, 0, 0 }, { 1, 1, 0 }, { 1, 1, 0 } };

        int m = matrix.length;
        int n = matrix[0].length;

        // while -> q.size() for loop -> dir loop

        // 1091 leetcode shortest path from 0,0 to m,n
        // can move in 8 dirs. assuming (0,0) is 0.
        // System.out.println(shortestPathAcross(matrix, m, n));

        // 994 leetcode - min number of minutes to elapse so no fresh oranges present
        // rottenOranges();

    }

    private static void rottenOranges() {

        int matrix[][] = new int[][] { { 2, 1, 1 }, { 1, 1, 0 }, { 0, 1, 1 } };

        int m = matrix.length;
        int n = matrix[0].length;

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0, count = 0;

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (matrix[i][j] == 1) {
                    ++fresh;
                } else if (matrix[i][j] == 2) {
                    q.add(new int[] { i, j });
                }
            }
        }

        while (!q.isEmpty()) {
            count++;

            for (int i = 0; i < q.size(); ++i) {
                int cur[] = q.poll();

                for (int[] dir : dir4) {
                    int r = cur[0] + dir[0];
                    int c = cur[1] + dir[1];

                    if (r<0 || c<0 || r>=m || c>=n || matrix[r][c] != 1) {
                        continue;
                    }
                    matrix[r][c] = 2;

                    q.add(new int[] { r, c });
                    --fresh;
                    if (fresh == 0) {
                        System.out.println("count = " + count);
                        return;
                    }
                }

            }
        }

        count = fresh != 0 ? -1 : count;
        System.out.println("count = " + -1);

    }

    private static int shortestPathAcross(int[][] matrix, int m, int n) {
        Queue<int[]> q = new LinkedList<>();
        boolean visited[][] = new boolean[m][n];
        int pathLength = 0;

        q.add(new int[] { 0, 0 });
        visited[0][0] = true;

        while (!q.isEmpty()) {
            ++pathLength;

            for (int k = 0; k < q.size(); ++k) {
                int[] cur = q.poll();

                for (int i = 0; i < dir8.length; ++i) {
                    int r = cur[0] + dir8[i][0];
                    int c = cur[1] + dir8[i][1];

                    if (r < 0 || c < 0 || r >= m || c >= n) {
                        continue;
                    }

                    else if (!visited[r][c] && matrix[r][c] == 0) {
                        if (r == m - 1 && c == n - 1) {
                            return pathLength + 1;
                        }
                        q.add(new int[] { r, c });
                        visited[r][c] = true;
                    }
                }
            }
        }
        return -1;
    }
}
