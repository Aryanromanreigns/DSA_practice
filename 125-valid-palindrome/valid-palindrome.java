class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();


        for(int i = 0 ; i < n ; i++){
            char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                ans.append(Character.toLowerCase(ch));
            }
        }


        int st = 0;
        int end = ans.length()-1;

        while(st < end){
            char stt = ans.charAt(st);
            char endd = ans.charAt(end);

            if(stt != endd){
                return false;
            }

            st++;
            end--;
        }

        return true;



        
    }
}