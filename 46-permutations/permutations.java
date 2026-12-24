class Solution {
    public void func(int[] nums , List<List<Integer>>ans , ArrayList<Integer>temp , int ind , int[] vis){
        if(temp.size() == nums.length){
            ans.add(new ArrayList<>(temp));
            return ;
        }

        if(ind == nums.length){
            return ;
        }

        if( vis[ind] == -1 ){
            vis[ind] = 1;
            temp.add(nums[ind]);
            func(nums , ans , temp , 0 , vis);
            temp.remove(temp.size()-1);
            vis[ind] = -1;
        }
        func(nums , ans , temp , ind + 1 , vis);


    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>>ans = new ArrayList<>();
        ArrayList<Integer>temp = new ArrayList<>();
        int[] vis = new int[nums.length];
        for(int i = 0 ; i < nums.length; i++){
            vis[i] = -1;
        }

        func(nums , ans , temp , 0 , vis);

        return ans;
    }
}