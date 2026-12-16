class Solution {
    public String func(int l , int r , String s , boolean ok){
        char[] arr = s.toCharArray();
        if(!ok){
            while(l < r){
                char temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;

                l++;
                r--;
            }
        }


        return new String(arr);
        
    }
    
    public String reverseStr(String s, int k) {
        int n = s.length();



        int cnt = 1;
        int l = 0;
        int r = 0;

        boolean ok = false;

        if(k >= n){
            return func(l , n-1 ,s , ok );
        }

        while(r < n){
            if(cnt < k){
                cnt++;
            }else{
                s = func(l , r , s , ok);
                ok = !ok;
                cnt = 1;
                l = r+1;
            }
            r++;
        }

        if(l < n) {
            s = func(l, n - 1, s, ok);
        }

        return s;
        
    }
}