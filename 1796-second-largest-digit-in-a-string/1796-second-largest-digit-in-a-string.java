class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1 ;
        for(char ch : s.toCharArray()){
            int digit = ch - '0' ;
            if(digit >= 0 && digit <= 9){
                if(digit > first){
                    second = first ;
                    first = digit ;
                }
                else if(digit > second && digit != first){
                    second = digit ;
                }
            }
        }
        return second ;
    }
}