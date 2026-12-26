class Solution {
    public long extremumRatioSum(int[] nums) {

        int n = nums.length;

        long ans = 1;
        long cnt = 1;

        for(int i = 1; i < n; i++){

            if(nums[i] == nums[i - 1]){
                cnt++;
            }
            else{
                cnt = 1;
            }

            ans += cnt;
        }

        return ans;
    }
}