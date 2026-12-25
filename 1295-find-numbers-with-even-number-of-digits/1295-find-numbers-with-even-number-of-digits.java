class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int i = 0; i <= nums.length - 1; i++) {
            int num = nums[i];
            int innerCount = 0;
            while(num > 0) {
                num = num / 10;
                innerCount++;
            }
            if(innerCount % 2 == 0) {
                count++;
            } else {
                innerCount = 0;
            }
        }
        return count;
    }
}