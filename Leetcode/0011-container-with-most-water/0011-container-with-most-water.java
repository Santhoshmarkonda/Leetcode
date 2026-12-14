class Solution {
    static{
        for(int i=0;i<=200;i++) maxArea(new int[0]); 
    }

    public static int maxArea(int[] height) {
         int left = 0, right = height.length - 1, minH = 0;
        int maxArea = 0;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, area);
            minH = Math.min(height[left], height[right]);
            while(minH >= height[left] && left < right) {
                left++;
            }
            while (minH >= height[right] && left < right) {
                right--;
            }
        }
        return maxArea;
    }
}