class Solution {
    public int func(int[] nums ,  int[] dp){
        // if(ind < 0) return 0;
        // if(ind == 0) return nums[ind];



        // if(dp[ind] != -1){
        //     return dp[ind];
        // }

        dp[0] = nums[0];
        

        int pick = Integer.MIN_VALUE;
        int notpick = Integer.MIN_VALUE;
        int maxvalue = 0;
        for(int ind = 1 ; ind < nums.length; ind++){
    
        pick = nums[ind] ;
        if(ind > 1)
        pick += dp[ind-2];
        notpick = dp[ind-1];

        dp[ind] = Math.max(pick , notpick);
        }
        return dp[nums.length-1] ;
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp , -1);
        return func(nums , dp);
        
    }
}