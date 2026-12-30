class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        List<Integer> li = new ArrayList<>();

        for(int i = 0; i <= nums1.length - 1; i++) {
            hm.put(nums1[i], 1);
        }

        for(int x : nums2) {
            if(hm.containsKey(x)) {
                hm.put(x, 2);
            }
        }

        for(int x : hm.keySet()) {
            if(hm.get(x) >= 2) {
                li.add(x);
            }
        }

        int[] newArr = new int[li.size()];
        for(int i = 0; i <= newArr.length - 1; i++) {
            newArr[i] = li.get(i);
        }
        return newArr;
    }
}