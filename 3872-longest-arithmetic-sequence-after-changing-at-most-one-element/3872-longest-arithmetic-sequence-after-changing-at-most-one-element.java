class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length ;
        int diff[] = new int[n] ;

        for(int i = 0 ; i < n - 1 ; i++){
            diff[i] = nums[i] - nums[i + 1] ;
        }

        int prefix[] = new int[n] ;
        int suffix[] = new int[n] ;

        prefix[0] = 1 ;
        prefix[1] = 2 ;
        for(int i = 2 ; i < n ; i++){
            if(diff[i - 2] == diff[i - 1]){
                prefix[i] = 1 + prefix[i - 1] ;
            }
            else{
                prefix[i] = 2 ;
            }
        }

        suffix[n - 1] = 1 ;
        suffix[n - 2] = 2 ;
        for(int i = n - 3 ; i >= 0 ; i--){
            if(diff[i] == diff[i + 1]){
                suffix[i] = 1 + suffix[i + 1] ;
            }
            else{
                suffix[i] = 2 ;
            }
        }

        int max = 0 ;
        for(int i = 0 ; i < n ; i++){
            max = Math.max(max,prefix[i]) ;
            max = Math.max(max,suffix[i]) ;
        }

        for(int i = 0 ; i < n ; i++){
            int l = (i == 0 ? 0 : prefix[i - 1]) ;
            int r = (i == n - 1 ? 0 : suffix[i + 1]) ;
            int temp = 1 + Math.max(l,r) ;
            if(i > 0 && i < n - 1){
                int d = nums[i - 1] - nums[i + 1] ;
                if(d % 2 == 0){
                    d = d / 2 ;
                    int left = l ;
                    int right = r ;

                    if(i > 1 && d != diff[i - 2]){
                        left = 1 ;
                    }

                    if(i < n - 2 && d != diff[i + 1]){
                        right = 1 ;
                    }

                    temp = Math.max(temp,1 + left + right) ;
                }
            }
            max = Math.max(max,temp) ;
        }
        return max ;
    }
}