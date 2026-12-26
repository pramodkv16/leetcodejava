class Solution {
    public int maximumDifference(int[] nums) {
        int maxDiff = -1;
        int minVal = nums[0];
        for(int i = 1; i <= nums.length - 1; i++) {
            minVal = Math.min(nums[i], minVal);
            if (nums[i] > nums[i - 1]) {
                maxDiff = Math.max(maxDiff, nums[i] - minVal);
            }
        }
        return maxDiff;
    }
}