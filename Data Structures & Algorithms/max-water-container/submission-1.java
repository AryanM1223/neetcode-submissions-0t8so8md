class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int right = n - 1;
        int left = 0;
        int area = 0;
        int maxArea = 0;

        while(left < right){
            area = (right - left)*Math.min(heights[left],heights[right]);
            maxArea = Math.max(maxArea,area);
            if(heights[left] > heights[right]){
                right--;
            }
            else{
                left++;
            }
        }

        return maxArea;
    }
}
