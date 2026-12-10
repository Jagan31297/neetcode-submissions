class Solution {
    public int trap(int[] height) {
        int total = 0;
        int i=0;
        int j=1;
        int temp = 0;
        int mini = 0;
        while(j<height.length){
            if(height[i] <= height[j]){
                total += temp;
                temp = 0;
                i = j;
                j++;
            }
            else{
                temp += (height[i] - height[j]);
                j++;
            }
        }
        if(temp > 0){
            j = height.length-1;
            int k = j-1;
            while(k>=i){
                if(height[j] > height[k]){
                    mini += (height[j] - height[k]);
                    k--;
                }
                else{
                    j = k;
                    k--;
                }
            }
        }
        return total + mini;
    }
}
