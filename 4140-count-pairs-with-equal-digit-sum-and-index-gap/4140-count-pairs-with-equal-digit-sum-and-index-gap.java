class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long res = 0;

        int[] digitSum = new int[n];
        for(int i=0 ; i<n ; i++){
            int temp = nums[i];
            while(temp > 0) {
                digitSum[i] += temp%10;
                temp /= 10;
            }
        }

        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=d ; i<n ; i++) map.put(digitSum[i] , map.getOrDefault(digitSum[i] , 0) + 1);

        for(int i=0 ; i<n-d ; i++){
            res += map.getOrDefault(digitSum[i] , 0);
            map.put(digitSum[i+d] , map.get(digitSum[i+d]) - 1);
        }

        return res;
    }
}