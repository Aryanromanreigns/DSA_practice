class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int low = 0;
        int cnt = 0;
        int maxi = 0;
        int i = 0;

        if(k == 0){
            for( i = 0 ; i < n; i++){
                if(nums[i] == 1){
                    cnt++;
                }
                else{
                    cnt = 0;
                }
                maxi = Math.max(maxi , cnt);
            }
            return maxi;
        }

        while(i < n){
            while(low < i && nums[i] == 0 && k == 0){
                if(nums[low] == 0){
                    k++;

                }
                low++;
                cnt--;
            }
            if(nums[i] == 1){
                cnt++;
            }
            if(nums[i] == 0 && k > 0){
                cnt++;
                k--;
            }
            maxi = Math.max(maxi , cnt);
            i++;

        }
        return maxi;
        
    }
}