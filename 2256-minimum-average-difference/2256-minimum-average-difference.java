class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length , minInd = 0;
        long rSum = 0 , lSum = 0 , minDiff = (long)1e11;

        for(int i=0 ; i<n ; i++) rSum += nums[i];

        for(int i=0 ; i<n ; i++){
            lSum += nums[i];
            rSum -= nums[i];

            long lAvg = lSum / (i+1);
            long rAvg = n-i-1 == 0 ? 0 : rSum / (n-i-1);
            if(Math.abs(lAvg - rAvg) < minDiff){
                minDiff = Math.abs(lAvg - rAvg);
                minInd = i;
            }
        }

        return minInd;
    }
}