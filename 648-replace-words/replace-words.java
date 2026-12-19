class Solution {
    public String replaceWords(List<String> dict, String sen) {
        StringBuilder ans = new StringBuilder();
        LinkedHashMap<Integer , String>mpp = new LinkedHashMap<>();

        int n = sen.length();
        String val = "";
        int index = 0;

        for(int i = 0 ; i < n; i++){
            char ch = sen.charAt(i);

            if(ch == ' '){
                if(!val.isEmpty())
                mpp.put(index++ , val);
                val = "";
            }
            else{
                val += ch;
            }
        }
        if(!val.isEmpty())
            mpp.put(index++ , val);

        for(int key : mpp.keySet()){
            String words = mpp.get(key);
            String replace = words;
            for(int i = 0 ; i < dict.size() ; i++){
                String word = dict.get(i);

                int j = 0;
                while(j < word.length() && j < words.length()){
                    if(word.charAt(j) == words.charAt(j)){
                        j++;
                    }
                    else{
                        break;
                    }

                    
                }
                if(j == word.length()){
                    if(word.length() < replace.length())
                    replace = word;
                }
            }

            mpp.put(key , replace);
        }

        for(String value : mpp.values()){
            ans.append(value);
            ans.append(" ");
        }

        return ans.toString().trim();

        
        
    }
}