class Solution {
    public int func(int n , int[] dp){
        if(n <= 1){
            return 1;
        }

        if(dp[n] != -1){
            return dp[n];
        }

        int one = func(n-1 , dp);
        int two = func(n-2 , dp);

        return dp[n] = one + two;
    }
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        for(int i = 0 ; i <= n ; i++){
            dp[i] = -1;
        }
        return func(n , dp);
        
    }
}