// class DSU{
//     HashMap<Integer,Integer> parent ;
//     DSU(){
//         parent = new HashMap<>() ;
//     }

//     void union(int n1,int n2){
//         int v = find(n2) ;
//         parent.put(n1,v) ;
//     }

//     int find(int n){
//         if(!parent.containsKey(n) || n == parent.get(n)) return n ;
//         return find(parent.get(n)) ;
//     }
// }
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // DSU dsu = new DSU() ;
        // for(int i = 0 ; i < operations.length ; i++){
        //     dsu.union(operations[i][0],operations[i][1]) ;
        // }

        // for(int i = 0 ; i < nums.length ; i++){
        //     nums[i] = dsu.find(nums[i]) ;
        // }
        // return nums ;
        HashMap<Integer,Integer> hm = new HashMap<>() ;
        for(int i = 0 ; i < nums.length ; i++){
            hm.put(nums[i],i) ;
        }
        for(int ops[] : operations){
            if(hm.containsKey(ops[0])){
                hm.put(ops[1],hm.get(ops[0])) ;
                nums[hm.get(ops[0])] = ops[1] ;
                hm.remove(ops[0]) ;
            }
        }
        return nums ;
    }
}