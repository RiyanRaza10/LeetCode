class Solution {
    public int largestIsland(int[][] grid) {
        int maxArea = 0;

        int m = grid.length , n = grid[0].length , grpNo = 1;
        int[][] group = new int[m][n]; // To store which cell belongs to which group
        for(int i=0 ; i<m ; i++) Arrays.fill(group[i] , -1);

        // To store no. of cells used by each group
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i=0 ; i<m ; i++){
            for(int j=0 ; j<n ; j++){

                if(grid[i][j] == 1 && group[i][j] == -1){
                    int currGrpSize = bfs(grid, group , i, j , grpNo);
                    maxArea = Math.max(maxArea , currGrpSize);
                    map.put(grpNo , currGrpSize);
                    grpNo++;
                }
                
            }
        }

        // For each 0 , check its 4 neighbouring diff groups
        for(int i=0 ; i<m ; i++){
            for(int j=0 ; j<n ; j++){

                if(grid[i][j] == 0){
                    // Add groups of all 4 directions in set
                    int up = i>0 ? group[i-1][j] : -1;
                    int down = i<m-1 ? group[i+1][j] : -1;
                    int left = j>0 ? group[i][j-1] : -1;
                    int right = j<n-1 ? group[i][j+1] : -1;

                    HashSet<Integer> set = new HashSet<>();
                    set.add(up);
                    set.add(down);
                    set.add(left);
                    set.add(right);
                    set.remove(-1);

                    int currArea = 0;
                    for(int grp : set) currArea += map.get(grp);

                    maxArea = Math.max(maxArea , currArea+1);
                    
                }
            }
        }

        return maxArea;
    }

    int bfs(int[][] grid , int[][] group , int row , int col , int grpNo){
        int m = grid.length , n = grid[0].length;
        int cellsVis = 0;

        int[][] dir = new int[][]{{0,1} , {1,0} , {-1,0} , {0,-1}};
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{row , col});
        group[row][col] = grpNo;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            cellsVis++;

            for(int i=0 ; i<4 ; i++){
                int nr = curr[0] + dir[i][0];
                int nc = curr[1] + dir[i][1];

                if(nr<0 || nr>=m || nc<0 || nc>=n || grid[nr][nc] == 0 || group[nr][nc] != -1) continue;
                group[nr][nc] = grpNo;

                q.offer(new int[]{nr , nc});
            }
        }

        return cellsVis;
        
    }
}