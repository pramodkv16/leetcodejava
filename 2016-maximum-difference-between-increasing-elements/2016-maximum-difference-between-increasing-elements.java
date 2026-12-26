class Solution {
    public int maximumDifference(int[] nums) {
        int maxDiff = -1;
        int minVal = Integer.MAX_VALUE;
        for(int i = 0; i <= nums.length - 1; i++) {
            minVal = Math.min(nums[i], minVal);
            if (nums[i] > minVal) {
                maxDiff = Math.max(maxDiff, nums[i] - minVal);
            }
        }
        return maxDiff;
    }
}