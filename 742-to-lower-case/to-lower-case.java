class Solution {
    public String toLowerCase(String s) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();

        for(int i = 0 ; i < n ; i++){
            if(s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'){
                char temp = (char)(s.charAt(i) - 'A' + 'a');
                ans.append(temp);
            }
            else
            ans.append(s.charAt(i));
        }
        

        return ans.toString();
    }
}