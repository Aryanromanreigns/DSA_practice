class Solution {
    public String truncateSentence(String s, int k) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();

        for(int i = 0 ; i < n ; i++){
            char ch = s.charAt(i);
            if(ch == ' '){
                k--;
                if(k == 0){
                    break;
                }
                ans.append(' ');
            }
            else{
                ans.append(ch);
            }

        }


        return ans.toString();
        
    }
}