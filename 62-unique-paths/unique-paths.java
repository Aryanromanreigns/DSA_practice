class Solution {
    public int func(int i , int j , int[][] dp){
        if(i < 0 || j < 0){
            return 0;
        }
        if(i == 0 && j == 0){
            return 1;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        int right = func(i , j-1 , dp);
        int down = func(i-1 , j , dp);

        return dp[i][j] = right + down;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m+1][n+1];
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n; j++){
                dp[i][j] = -1;
            }
        }
        return func(m-1 , n-1 , dp );
        
    }
}