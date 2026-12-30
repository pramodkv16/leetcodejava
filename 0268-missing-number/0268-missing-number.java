class Solution {
    public int missingNumber(int[] nums) {
        // int xor = 0;
        // for(int i = 0; i <= nums.length; i++) {
        //     xor = xor ^ i;
        // }
        // for(int i = 0; i <= nums.length - 1; i++) {
        //     xor = xor ^ nums[i];
        // }
        // return xor;

        //another approach
        int i = 0;
        while(i < nums.length) {
            int correctIndex = nums[i];
            if(nums[i] < nums.length && nums[i] != nums[correctIndex]) {
                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            }
            else {
                i++;
            }
        }

        for(int j = 0; j <= nums.length - 1; j++) {
            if(nums[j] != j) {
                return j;
            }
        }
        return nums.length;

    }
}

