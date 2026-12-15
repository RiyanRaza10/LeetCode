class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length , n = land[0].length;

        boolean[][] vis = new boolean[m][n];
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0 ; i<m ; i++){
            for(int j=0 ; j<n ; j++){
                if(land[i][j] == 1 && !vis[i][j]){
                    bfs(land , vis , list , i , j);
                }
            }
        }

        int[][] res = new int[list.size()][4];
        for(int i=0 ; i<list.size() ; i++){
            res[i][0] = list.get(i).get(0);
            res[i][1] = list.get(i).get(1);
            res[i][2] = list.get(i).get(2);
            res[i][3] = list.get(i).get(3);
        }

        return res;
    }

    void bfs(int[][] land , boolean[][] vis , List<List<Integer>> list , int sr , int sc){
        int m = land.length , n = land[0].length;
        int lr = sr , lc = sc; // last row , last col of curr group

        int[][] dir = new int[][]{{0,1} , {1,0} , {-1,0} , {0,-1}};
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{sr , sc});
        vis[sr][sc] = true;

        while(!q.isEmpty()){
            int[] curr = q.poll();

            for(int i=0 ; i<4 ; i++){
                int nr = curr[0] + dir[i][0];
                int nc = curr[1] + dir[i][1];

                if(nr<0 || nr>=m || nc<0 || nc>=n || vis[nr][nc] || land[nr][nc] == 0) continue;
                vis[nr][nc] = true;
                q.offer(new int[]{nr , nc});

                lr = Math.max(lr , nr);
                lc = Math.max(lc , nc);
            }

        }

        list.add(Arrays.asList(sr , sc , lr , lc));
    }
}