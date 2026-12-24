class Solution {
    public void func(int[] candidates , int k , int ind , List<List<Integer>>ans , ArrayList<Integer>temp){
        if(ind == candidates.length){
            if(k == 0){
                ans.add(new ArrayList<>(temp));

            }
            return;
        }
        if(k >= candidates[ind]){
        temp.add(candidates[ind]);
        func(candidates , k - candidates[ind] , ind, ans , temp);
        temp.remove(temp.size()- 1);
        }

        func(candidates , k , ind + 1 , ans , temp);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer>temp = new ArrayList<>();

        func(candidates , target , 0 , ans , temp);

        return ans;


        
    }
}