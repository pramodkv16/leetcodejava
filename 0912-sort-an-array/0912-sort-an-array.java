class Solution {
    public int[] sortArray(int[] nums) {
        mergesort(nums, 0, nums.length - 1);
        return nums;
    }

    public static void mergesort(int[] nums, int low, int high) {
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        mergesort(nums, low, mid);
        mergesort(nums, mid + 1, high);
        merge(nums, low, mid, high);
    }

    static void merge(int[] nums, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];
        int left = low;
        int right = mid + 1;
        int x = 0;

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                temp[x++] = nums[left++];
            } else {
                temp[x++] = nums[right++];
            }
        }
        while (left <= mid) {
            temp[x++] = nums[left++];
        }
        while (right <= high) {
            temp[x++] = nums[right++];
        }

        for (int i = 0, j = low; i < temp.length; i++, j++) {
            nums[j] = temp[i];
        }
    }
}