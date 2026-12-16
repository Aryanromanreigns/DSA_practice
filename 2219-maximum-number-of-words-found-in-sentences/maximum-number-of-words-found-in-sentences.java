class Solution {
    public int mostWordsFound(String[] sen) {
        int n = sen.length;
        int cnt = 0;

        int maxi = cnt;

        for(int i = 0 ; i < n ; i++){
            String[] arr = sen[i].split(" ");
            maxi = Math.max(maxi , arr.length);
        }
        return maxi;
        
    }
}