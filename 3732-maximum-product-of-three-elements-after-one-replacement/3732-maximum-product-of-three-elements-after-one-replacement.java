class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length ;
        int max1 = nums[n-1],max2= nums[n-2],max3 = nums[n-3];
        int min1 = nums[0],min2 = nums[1];
        long ans = Long.MIN_VALUE;
        long base = 100000 ;
        ans = Math.max(ans,max1*max2*max3);
        ans = Math.max(ans, max1*min1*min2);

        ans = Math.max(ans,base*max1*max2);
        ans = Math.max(ans,min1*min2*base);
        ans = Math.max(ans,base*max1*min1);

        ans = Math.max(ans,-base*max1*max2);
        ans = Math.max(ans,-base*min1*min2);
        ans = Math.max(ans,-base*max1*min1);
        
        return ans ;
    }
}