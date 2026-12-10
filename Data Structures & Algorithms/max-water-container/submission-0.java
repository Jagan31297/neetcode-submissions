class Solution {
    public int maxArea(int[] heights) {
        int i = 0;
        int j = heights.length-1;
        int maxArea = 0;
        while(i<j){
            int width = j - i;
            int height = Math.min(heights[i], heights[j]);
            int temp = width * height;
            maxArea = Math.max(maxArea, temp);
            if(heights[i] > heights[j]){
                j--;
            }
            else{
                i++;
            }
        }
        return maxArea;
    }
}
