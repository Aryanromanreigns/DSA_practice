class Solution {
    public String restoreString(String s, int[] indices) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        ans.setLength(n);
        // int ind = 0;

        for(int i = 0 ; i <n ; i++){
            char ch = s.charAt(i);
            int ind = indices[i];
            ans.setCharAt(ind , ch);


        }

        return ans.toString();
        
    }
}