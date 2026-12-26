class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int cnt = 0;
        LinkedHashMap<Character , Integer>mpp = new LinkedHashMap<>();
        int n = chars.length();
        int m = word.length();

        for(int i = 0 ; i < m ; i++){
            char ch = word.charAt(i);
            mpp.put(ch , mpp.getOrDefault(ch , 0)+1);
        }

        for(int i = 0 ; i < n ; i++){
            char ch = chars.charAt(i);
            for(Character wor : mpp.keySet()){
                int val = mpp.get(wor);
                if(ch == wor){
                    if(limits[i] < val){
                        cnt += limits[i];
                    }
                    else{
                        cnt += val;
                    }
                }
            }
        }
        return cnt;
        
    }
}