class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=0 ; i<nums.length ; i++) map.put(nums[i] , i); // map value to its idx

        for(int[]op : operations){
            map.put(op[1] , map.get(op[0])); // Update value for index
            map.remove(op[0]); // Remove old value from map
        }

        // Update new values in nums
        for(int key : map.keySet()) nums[map.get(key)] = key;

        return nums;
    }
}