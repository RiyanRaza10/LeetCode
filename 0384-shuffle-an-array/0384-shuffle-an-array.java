class Solution {
    int[] orig;
    int[] shuff;

    public Solution(int[] nums) {
        shuff = nums;
        orig = new int[nums.length];
        for(int i=0 ; i<nums.length ; i++) orig[i] = nums[i];
    }
    
    public int[] reset() {
        return orig;
    }
    
    public int[] shuffle() {
        nextPerm(shuff);
        return shuff;
    }

    void nextPerm(int[] nums){
        int n = nums.length;
        int ind = -1;
        for(int i=n-1 ; i>0 ; i--){
            if(nums[i-1] < nums[i]){
                ind = i-1;
                break;
            }
        }

        if(ind == -1){
            reverse(nums , 0 , n-1);
            return;
        }

        for(int i=n-1 ; i>=ind ; i--){
            if(nums[i] > nums[ind]){
                int temp = nums[i];
                nums[i] = nums[ind];
                nums[ind] = temp;
                break;
            }
        }

        reverse(nums , ind+1 , n-1);
    }

    void reverse(int[] nums , int i , int j){
        while(i <= j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */