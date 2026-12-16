class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        int maxDist = -1;

        boolean[][] vis = new boolean[n][n];
        int[][] dir = new int[][] {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
        Queue<int[]> q = new ArrayDeque<>();

        // Multi source bfs
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) q.offer(new int[] {i , j , 0});
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            if(grid[curr[0]][curr[1]] == 0) maxDist = Math.max(maxDist , curr[2]);

            for (int i = 0; i < 4; i++) {
                int nr = curr[0] + dir[i][0];
                int nc = curr[1] + dir[i][1];

                if (nr < 0 || nr >= n || nc < 0 || nc >= n || vis[nr][nc] || grid[nr][nc] == 1) continue;
                vis[nr][nc] = true;
                q.offer(new int[]{nr, nc, curr[2] + 1});
            }
        }

        return maxDist;
    }
}