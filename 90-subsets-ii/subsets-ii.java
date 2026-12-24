class Solution {
    public void func(int[] nums , List<List<Integer>>ans , ArrayList<Integer>temp , int ind){
        if(ind == nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[ind]);
        func(nums , ans ,temp , ind + 1);
        temp.remove(temp.size()-1);

        int next = ind + 1;
        while(next < nums.length && nums[next] == nums[ind]){
            next++;
        }

        func(nums , ans , temp , next);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer>temp = new ArrayList<>();

        func(nums , ans , temp , 0);

        return ans;
        
    }
}