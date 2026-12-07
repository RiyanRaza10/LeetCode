class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int custSatisfied = 0;
        int maxCustDuringGrumpyHours = 0;
        int custDuringGrumpyHours = 0;
        int n = grumpy.length;
        
        for(int i=0 ; i<n ; i++){
            if(grumpy[i] == 0) custSatisfied += customers[i];
            else if(grumpy[i] == 1) custDuringGrumpyHours += customers[i];
            
            if(i >= minutes && grumpy[i-minutes] == 1) custDuringGrumpyHours -= customers[i-minutes];

            maxCustDuringGrumpyHours = Math.max(maxCustDuringGrumpyHours , custDuringGrumpyHours);
        }

        return custSatisfied + maxCustDuringGrumpyHours;
    }
}