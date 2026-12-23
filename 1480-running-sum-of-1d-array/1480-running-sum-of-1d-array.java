class Solution {
    public int[] runningSum(int[] nums) {
        int[] ans = new int[nums.length];
        ans[0] = nums[0];
        //int sum = 0;
        for(int i = 1; i < nums.length; i++) {
            // int elem = nums[i];
            // sum += elem;
            // ans[i] = sum;
            ans[i] = ans[i - 1] + nums[i];
        }
        return ans;
    }
}