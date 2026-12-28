class Solution {
    public int[][] colorGrid(int n, int m, int[][] sources) {
        int[][] grid = new int[n][m];
        Arrays.sort(sources , (a,b) -> b[2] - a[2]);

        int[][] dir = new int[][]{{0,1} , {1,0} , {-1,0} , {0,-1}};
        Queue<int[]> q = new ArrayDeque<>();
        for(int[] ar : sources){
            grid[ar[0]][ar[1]] = ar[2];
            q.offer(ar);
        }

        while(!q.isEmpty()){
            int[] curr = q.poll();

            for(int i=0 ; i<4 ; i++){
                int nr = curr[0] + dir[i][0];
                int nc = curr[1] + dir[i][1];

                if(nr < 0 || nr >= n || nc < 0 || nc >= m || grid[nr][nc] != 0) continue;

                grid[nr][nc] = curr[2];
                q.offer(new int[]{nr , nc , curr[2]});
            }
        }

        return grid;
    }
}