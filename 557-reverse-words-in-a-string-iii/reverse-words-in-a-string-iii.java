class Solution {
    public String func(int l , int r , StringBuilder s){
        while(l < r){
            char temp = s.charAt(l);
            s.setCharAt(l , s.charAt(r));
            s.setCharAt(r , temp);

            l++;
            r--;
        }
        return s.toString();
    }
    public String reverseWords(String s) {
        int n = s.length();
        int l = 0;
        StringBuilder str = new StringBuilder();

        for(int i = 0 ; i < n; i++){
            if(s.charAt(i) == ' '){
                func(l , i-1 , str);
                str.append(' ');
                l = i+1;

            }else{
                str.append(s.charAt(i));

            }
        }

        func(l , n-1 , str);

        return str.toString();


        
        
    }
}