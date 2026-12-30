class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0;
        int j;
        for(j = i + 1; j <= nums.length - 1; j++) {
            if(nums[i] != nums[j]) {
                int temp = nums[i + 1];
                nums[i + 1] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
        return i + 1;
    }
}