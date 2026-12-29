class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashMap<Integer, Integer> h = new HashMap<>();
        List<Integer> li = new ArrayList<>();

        for(int y : nums) {
            h.put(y, h.getOrDefault(y, 0) + 1);
        }

        for(int x : h.keySet()) {
            if(h.get(x) == 2) {
                li.add(x);
            }
        }
        return li;
    }
}