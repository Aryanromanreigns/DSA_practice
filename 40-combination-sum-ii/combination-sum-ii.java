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
            func(candidates , k-candidates[ind] , ind + 1 , ans , temp);
            temp.remove(temp.size()-1);
        }
        int next = ind + 1;
        while(next < candidates.length && candidates[next] == candidates[ind]){
            next++;
        }

        func(candidates , k , next , ans , temp);


    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer>temp = new ArrayList<>();
        Arrays.sort(candidates);

        func(candidates , target , 0 , ans , temp);

        return ans;
        
    }
}