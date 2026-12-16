class Solution {
    public String interpret(String s) {
        // PriorityQueue stack = new PriorityQueue();
        Stack<Character>st = new Stack<>();
        StringBuilder ans = new StringBuilder();

        int n = s.length();
        for(int i = 0 ; i < n; i++){
            if(!st.isEmpty()){
                if(st.peek() == '(' && s.charAt(i) == ')'){
                    st.pop();
                    st.add('o');
                }
            }
            if(s.charAt(i) == ')'){
                continue;
            }
            else
            st.add(s.charAt(i));
        }
        int ind = 0;
        while(!st.isEmpty()){
            if(st.peek() == '(' ){
                st.pop();
            }
            else{
                ans.append(st.peek());
                st.pop();
            }
        }

        int stt = 0;
        int end = ans.length()-1;

        while(stt < end){
            char temp = ans.charAt(stt);
            ans.setCharAt(stt , ans.charAt(end));
            ans.setCharAt(end , temp);

            stt++;
            end--;
        }

        return ans.toString();



        
    }
}