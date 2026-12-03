class Solution {
    // Keep track of overflow
    public int minimumCost(int[] nums, int k) {
        long availRes = k;
        long totalCost = 0 , opCost = 1;
        long mod = (long)1e9 + 7;

        for(int val : nums){
            if(availRes - val >= 0) availRes -= val;
            else{
                long opReq = (long)Math.ceil(((double)val - availRes) / k);
    
                availRes += ((long)opReq * k);
                availRes -= val;

                totalCost += (((long)opReq * opCost))%mod;
                totalCost %= mod;

                long extra = opReq-1;
                long extraCost = ((long)extra * (extra+1) / 2)%mod;
                
                totalCost += extraCost;
                totalCost %= mod;

                opCost += opReq;
                opCost %= mod;
            }
        }

        return (int)(totalCost % mod);
    }
}