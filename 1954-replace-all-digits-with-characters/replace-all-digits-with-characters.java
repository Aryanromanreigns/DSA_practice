class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        char last = 'a';

        for(int i = 0 ; i < n ; i++){
            char ch = s.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                last = ch;
                ans.append(last);
            }else{
                char chh = (char)(last + (ch - '0'));
                ans.append(chh);
            }

        }
        return ans.toString();

        
    }
}