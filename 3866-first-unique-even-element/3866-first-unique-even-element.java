class Solution {
    public int firstUniqueEven(int[] nums) {
        int i = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for(int num : nums){
            if(num % 2 == 0 && map.get(num) == 1){
                return num;
            }
        }
        return -1;
    }
}