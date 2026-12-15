class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int maxWater = 0;
        while (l < r) {
            int container = Math.min(heights[l], heights[r]) * (r - l);
            maxWater = Math.max(maxWater, container);
            if (heights[l] <= heights[r]) {
                l += 1;
            } else {
                r -= 1;
            }
        }
        return maxWater;
    }
}
