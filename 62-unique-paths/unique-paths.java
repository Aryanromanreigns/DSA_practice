class Solution {
    public int func(int i , int j , int[][] dp){
        // if(i < 0 || j < 0){
        //     return 0;
        // }
        // if(i == 0 && j == 0){
        //     return 1;
        // }

        // if(dp[i][j] != -1){
        //     return dp[i][j];
        // }

        dp[0][0] = 1;


        for(int ind = 0 ; ind <= i ; ind++){
            for(int k = 0 ; k <= j ; k++){
                int right = 0;
                int left = 0;

                if(ind == 0 && k == 0)continue;
                else{
                if(k > 0)
                right = dp[ind][k-1];
                if(ind > 0)
                left = dp[ind-1][k];

                dp[ind][k] =  right + left;
                }

            }
        }

        return dp[i][j];



        // int right = func(i , j-1 , dp);
        // int down = func(i-1 , j , dp);

        // return dp[i][j] = right + down;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n; j++){
                dp[i][j] = -1;
            }
        }
        return func(m-1 , n-1 , dp );
        
    }
}