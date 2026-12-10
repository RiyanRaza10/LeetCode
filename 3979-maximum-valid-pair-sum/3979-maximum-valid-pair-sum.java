class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        int n = nums.length , maxSum = 0;
        int[] maxFromRightTill = new int[n];
        maxFromRightTill[n-1] = nums[n-1];
        for(int i=n-2 ; i>=0 ; i--) maxFromRightTill[i] = Math.max(nums[i] , maxFromRightTill[i+1]);

        for(int i=0 ; i<n-k; i++){
            maxSum = Math.max(maxSum , nums[i] + maxFromRightTill[i+k]);
        }

        return maxSum;
    }
}