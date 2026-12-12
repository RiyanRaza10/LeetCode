class Solution {
    public long maxProduct(int[] nums) {
        // Key idea : Take largest and secLargest abs nums[i]
        //            Multiply it with 1e5
        int n = nums.length;
        int max = Integer.MIN_VALUE , secMax = Integer.MIN_VALUE;

        for(int i=0 ; i<n ; i++){
            int abs = Math.abs(nums[i]);
            if(abs >= max){
                secMax = max;
                max = abs;
            }
            else if(abs < max && abs > secMax) secMax = abs;
        }

        return (long)max * secMax * 100000L;
    }
}