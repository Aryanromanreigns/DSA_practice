class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int low = 0;
        int high = 0;
        int mini = Integer.MAX_VALUE;

        int sum = 0;

        while(high < n){
            sum += nums[high];

            while(sum >= target){
            
                    mini = Math.min(mini , high - low + 1);
                
                sum -= nums[low];
                low++;
            }
            high++;
        }
        if(mini == Integer.MAX_VALUE){
            return 0;
        }
        return mini;
        
    }
}