class Solution {
    Integer[][] dp = new Integer[501][501];
    public int minInsertions(String s) {
        return dfs(s , 0 , s.length()-1);
    }

    int dfs(String s , int l , int r){
        if(l >= r) return 0;
        
        if(dp[l][r] != null) return dp[l][r];

        if(s.charAt(l) == s.charAt(r)) return dp[l][r] = dfs(s , l+1 , r-1);

        return dp[l][r] = 1 + Math.min(dfs(s , l+1 , r) , dfs(s , l , r-1));
    }
}