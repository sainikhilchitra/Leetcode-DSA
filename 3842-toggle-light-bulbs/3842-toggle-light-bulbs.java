class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101] ;
        for(int ele : bulbs){
            on[ele] = !on[ele] ;
        }

        List<Integer> res = new ArrayList<>() ;
        for(int i = 1 ; i <= 100 ; i++){
            if(on[i]){
                res.add(i) ;
            }
        }
        return res ;
    }
}