class Solution {

    boolean check(String s, String sub, int i, int j, HashMap<Character,HashSet<Character>> dict){
        int idx = 0 ;
        while(i <= j){
            if(s.charAt(i) != sub.charAt(idx)){
                if(!dict.containsKey(sub.charAt(idx))) return false ;
                else if(!dict.get(sub.charAt(idx)).contains(s.charAt(i))) return false ;
            }
            i++ ;
            idx++ ;
        }
        return true ;
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> dict = new HashMap<>() ;
        for(int i = 0 ; i < mappings.length ; i++){
            if(!dict.containsKey(mappings[i][0])){
                dict.put(mappings[i][0],new HashSet<>()) ;
            }
            dict.get(mappings[i][0]).add(mappings[i][1]) ;
        }

        int subLength = sub.length() ;
        for(int i = subLength - 1 ; i < s.length() ; i++){
            if(check(s,sub,i - subLength + 1,i,dict)) return true ;
        }
        return false ;
    }
}