class Solution {
    public void rotate(int[] nums, int k) {
        k = k % nums.length;
        int[] b = new int[nums.length];
        int j = 0;
        for(int i = nums.length - k; i <= nums.length - 1; i++) {
            b[j] = nums[i];
            j++;
        }
        for(int i = 0; i <= nums.length - k -1; i++) {
            b[j] = nums[i];
            j++;
        }
        for(int i = 0; i <= b.length - 1; i++) {
            nums[i] = b[i];
        }
    }
}