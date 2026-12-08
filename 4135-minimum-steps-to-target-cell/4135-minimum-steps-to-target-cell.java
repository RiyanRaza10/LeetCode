class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length , n = grid[0].length;
        
        boolean[][] vis = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{target[0] , target[1] , 0});

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int cr = curr[0];
            int cc = curr[1];
            int currSteps = curr[2];

            if(cr < 0 || cr >=m || cc < 0 || cc >= n) return currSteps;
            if(vis[cr][cc]) continue;
            
            int currCell = grid[cr][cc];
            vis[cr][cc] = true;
            
            if(isUp(currCell)) q.offer(new int[]{cr-1 , cc , currSteps+1});
            if(isRight(currCell)) q.offer(new int[]{cr , cc+1 , currSteps+1});
            if(isDown(currCell)) q.offer(new int[]{cr+1 , cc , currSteps+1});
            if(isLeft(currCell)) q.offer(new int[]{cr , cc-1 , currSteps+1});
        }

        // No path
        return -1;
    }

    boolean isUp(int n){return (n&1) == 1;}
    boolean isRight(int n) {return ((n >> 1) & 1) == 1; }
    boolean isDown(int n){ return ((n >> 2) & 1) == 1;}
    boolean isLeft(int n){ return n>=8;}
}