class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long subMins = 0;
        int[] pse = new int[n];
        int[] nse = new int[n];

        Deque<Integer> dq = new ArrayDeque<>();

        // Compute subarray minimums for all subarrays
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

        dq.clear();

        for(int i=0 ; i<n ; i++){
            subMins += ((long)i - pse[i]) * ((long)nse[i] - i) * ((long)nums[i]);
        }

        // Compute subarray maximums for all subarrays
        long subMaxs = 0;
        int[] pge = new int[n];
        int[] nge = new int[n];

        for(int i=0 ; i<n ; i++){
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) dq.pollLast();

            pge[i] = dq.isEmpty() ? -1 : dq.peekLast();
            dq.offerLast(i);
        }

        dq.clear();

        for(int i=n-1 ; i>=0 ; i--){
            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) dq.pollLast();

            nge[i] = dq.isEmpty() ? n : dq.peekLast();
            dq.offerLast(i);
        }

        for(int i=0 ; i<n ; i++){
            subMaxs += ((long)i - pge[i]) * ((long)(nge[i]) - i) * ((long)nums[i]);
        }

        return subMaxs - subMins;
    }
}