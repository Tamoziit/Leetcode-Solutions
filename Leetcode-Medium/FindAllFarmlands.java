import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FindAllFarmlands {
    /**
     * BFS
     * Time: O(M * N)
     * Space: O(M * N)
     * M, N = dimensions of M x N land
     */
    int[][] dirs = { { -1, 0 }, { 0, -1 }, { 0, 1 }, { 1, 0 } };

    private boolean isWithinFarm(int x, int y, int N, int M) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }

    private int[] BFS(Queue<int[]> q, int[][] land, boolean[][] visited) {
        int[] curr = new int[] { 0, 0 };

        while (!q.isEmpty()) {
            curr = q.remove();

            int x = curr[0];
            int y = curr[1];

            for (int[] dir : dirs) {
                int newX = x + dir[0], newY = y + dir[1];

                if (isWithinFarm(newX, newY, land.length, land[0].length)
                        && !visited[newX][newY] && land[newX][newY] == 1) {
                    visited[newX][newY] = true;
                    q.add(new int[] { newX, newY });
                }
            }
        }

        return curr;
    }

    public int[][] findFarmland1(int[][] land) {
        boolean[][] visited = new boolean[land.length][land[0].length];
        List<int[]> ans = new ArrayList<>();

        for (int row1 = 0; row1 < land.length; row1++) {
            for (int col1 = 0; col1 < land[0].length; col1++) {
                if (land[row1][col1] == 1 && !visited[row1][col1]) {
                    Queue<int[]> q = new LinkedList<>();

                    q.add(new int[] { row1, col1 });
                    visited[row1][col1] = true;

                    int[] last = BFS(q, land, visited);

                    ans.add(new int[] { row1, col1, last[0], last[1] });
                }
            }
        }

        return ans.toArray(new int[0][]);
    }

    /**
     * Greedy
     * Time: O(M * N)
     * Space: O(1)
     * M, N = dimensions of M x N land
     */
    public int[][] findFarmland2(int[][] land) {
        int N = land.length, M = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for (int row1 = 0; row1 < N; row1++) {
            for (int col1 = 0; col1 < M; col1++) {
                if (land[row1][col1] == 1) {
                    int x = row1, y = col1;

                    for (x = row1; x < N && land[x][col1] == 1; x++) {
                        for (y = col1; y < M && land[x][y] == 1; y++) {
                            land[x][y] = 0;
                        }
                    }

                    int[] arr = new int[] { row1, col1, x - 1, y - 1 };
                    ans.add(arr);
                }
            }
        }

        return ans.stream().toArray(int[][]::new);
    }
}