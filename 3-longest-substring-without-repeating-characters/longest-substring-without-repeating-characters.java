class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int low = 0;
        int high = 0;
        int maxi = 0;

        HashMap<Character , Integer>mpp = new HashMap<>();

        while(high < n){
            char ch = s.charAt(high);
            mpp.put(ch , mpp.getOrDefault(ch , 0)+1);

            while(mpp.get(ch) > 1){
                char chh = s.charAt(low);
                mpp.put(chh , mpp.get(chh)-1);
                low++;

                if(mpp.get(chh) == 0){
                    mpp.remove(chh);
                }
           
            }

            maxi = Math.max(maxi , high - low + 1);
            high++;
        }

        return maxi;
        
    }
}