class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[2*nums.length];
        int i;
        int k = 0;
        for (i=0; i<nums.length; i++){
            ans[i] = nums[i];
            k++;
        }
        i=0;
        for (; k< 2*nums.length; k++){
            ans[k] = nums[i];
            i++;
        } 
        return ans;
    }
}