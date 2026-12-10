class Solution {
    public int[] runningSum(int[] nums) {
        int i, rsum = 0;
        int[] arr = new int[nums.length];
        for (i=0; i<nums.length; i++){
            rsum += nums[i];
            arr[i] = rsum;
        }
        for (i=0; i<nums.length; i++){
            nums[i] = arr[i];
        }
        return nums;
    }
}