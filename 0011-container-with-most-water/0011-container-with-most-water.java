class Solution {
    public int maxArea(int[] height) {
        int area = 0;
        int i = 0;
        int j = height.length - 1;
        while(i < j) {
            int newHei = Math.min(height[i], height[j]);
            int width = j - i;
            int newArea = newHei * width;
            if(newArea > area) {
                area = newArea;
            }
            if(height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }
        return area;

    }
}