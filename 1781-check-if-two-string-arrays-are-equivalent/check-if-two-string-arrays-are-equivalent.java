class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        int n = word1.length;
        int m = word2.length;

        StringBuilder one = new StringBuilder();
        StringBuilder two = new StringBuilder();

        for(int i = 0 ; i < n ; i++){
            one.append(word1[i]);
        }

        for(int i = 0 ; i < m ; i++){
            two.append(word2[i]);
        }

        int i = 0 , j = 0;
        int nn = one.length();
        int mm = two.length();

        if(nn != mm){
            return false;
        }

        while(i < nn && j < mm){
            char first = one.charAt(i);
            char second = two.charAt(j);

            if(first != second){
                return false;
            }

            i++;
            j++;
        }

        return true;



        
        
    }
}