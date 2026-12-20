class Solution {
    public int sumSubarrayMins(int[] nums) {
        int n = nums.length;
        int[] pse = new int[n];
        int[] nse = new int[n];

        Deque<Integer> dq = new ArrayDeque<>();

        for(int i=0 ; i<n ; i++){
            while(!dq.isEmpty() && nums[dq.peekLast()] > nums[i]) dq.pollLast();

            pse[i] = dq.isEmpty() ? -1 : dq.peekLast();
            dq.offerLast(i);
        }

        dq.clear();

        for(int i=n-1 ; i>=0 ; i--){
            while(!dq.isEmpty() && nums[dq.peekLast()] >= nums[i]) dq.pollLast();

            nse[i] = dq.isEmpty() ? n : dq.peekLast();
            dq.offerLast(i);
        }

        int mod = (int)(1e9 + 7);
        long res = 0;
        for(int  i=0 ; i<n ; i++){
            res += (((long)i - pse[i]) * ((long)nse[i] - i) * (long)nums[i])%mod;
            res %= mod;
        }        

        return (int)(res%mod);
    }
}