class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = t.length() ;
        int prefix[] = new int[n] ;
        int suffix[] = new int[n] ;

        int idx = 0 ; 
        for(int i = 0 ; i < n && idx < s.length() ; i++){
            if(s.charAt(idx) == t.charAt(i)){
                prefix[i] = 1 ;
                idx++ ;
            }
        }

        for(int i = 1 ; i < n ; i++){
            prefix[i] = prefix[i] + prefix[i - 1] ;
        }
        idx = s.length() - 1 ;
        for(int i = n - 1 ; i >= 0 && idx >= 0 ; i--){
            if(s.charAt(idx) == t.charAt(i)){
                suffix[i] = 1 ;
                idx-- ;
            }
        }
        for(int i = n - 2 ; i >= 0 ; i--){
            suffix[i] = suffix[i] + suffix[i + 1] ;
        }

        for(int i = 0 ; i < n ; i++){
            int count = (i == 0) ? 0 : prefix[i - 1] ;
            count += (i == n - 1) ? 0 : suffix[i + 1] ;

            if(count + 1 == s.length()) return true ; 
        }
        return false ;
    }
}