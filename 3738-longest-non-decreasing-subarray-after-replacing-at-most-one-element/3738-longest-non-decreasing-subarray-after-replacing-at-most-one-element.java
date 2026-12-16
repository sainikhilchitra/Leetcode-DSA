class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length ;
        int prefix[] = new int[n] ;
        int suffix[] = new int[n] ;

        prefix[0] = 1 ;
        for(int i = 1 ; i < n ; i++){
            prefix[i] = 1 ;
            if(nums[i - 1] <= nums[i]){
                prefix[i] += prefix[i - 1] ; 
            }
        }

        suffix[n - 1] = 1 ;
        for(int i = n - 2 ; i >= 0 ; i--){
            suffix[i] = 1 ;
            if(nums[i] <= nums[i + 1]){
                suffix[i] += suffix[i + 1] ;
            }
        }

        int ans = 0 ;
        for(int i = 0 ; i < n ; i++){
            ans = Math.max(ans,prefix[i]) ;
            ans = Math.max(ans,suffix[i]) ;
        }

        for(int i = 0 ; i < n ; i++){
            int left = (i == 0 ? 0 : prefix[i - 1]) ;
            int right = (i == n - 1 ? 0 : suffix[i + 1]) ;
            int temp = 1 + left + right ;
            if(i > 0 && i < n - 1){
                if(nums[i - 1] > nums[i + 1]){
                    temp = Math.max(1 + left, 1 + right) ;
                }
            }
            ans = Math.max(ans,temp) ;
        }

        return ans ;
    }
}