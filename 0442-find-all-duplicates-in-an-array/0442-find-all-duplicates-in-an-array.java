class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        //HashMap<Integer, Integer> h = new HashMap<>();
        //List<Integer> li = new ArrayList<>();

        // for(int y : nums) {
        //     h.put(y, h.getOrDefault(y, 0) + 1);
        // }

        // for(int x : h.keySet()) {
        //     if(h.get(x) == 2) {
        //         li.add(x);
        //     }
        // }
        // return li;
        // List<Integer> li = new ArrayList<>();
        // for(int i = 0; i <= nums.length - 1; i++) {
        //     int val = Math.abs(nums[i]);
        //     int newIndex = val - 1;

        //     if(nums[newIndex] < 0) {
        //         li.add(val);
        //     } else {
        //         nums[newIndex] = -nums[newIndex];
        //     }
        // }
        // return li;
        List<Integer> li = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            while (nums[i] != nums[nums[i] - 1]) {
                int correct = nums[i] - 1;
                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
        }
        for(int j = 0; j <= nums.length - 1; j++) {
            if(nums[j] != j + 1) {
                li.add(nums[j]);
            }
        }
        return li;
        
    }
}