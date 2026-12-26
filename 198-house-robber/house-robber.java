class Solution {
    public int func(int[] nums , int ind , int[] dp){
        if(ind < 0) return 0;
        if(ind == 0) return nums[ind];

        if(dp[ind] != -1){
            return dp[ind];
        }
        

        int pick = Integer.MIN_VALUE;
        if(ind - 1 >= 0)
        pick = nums[ind] + func(nums , ind-2 , dp);
        int notpick = func(nums , ind-1 , dp);

        return dp[ind] = Math.max(pick , notpick);
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp , -1);
        return func(nums , nums.length-1 , dp);
        
    }
}