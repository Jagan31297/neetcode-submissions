class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] suffixArray = new int[nums.length];
        int[] prefixArray = new int[nums.length];
        suffixArray[0] = 1;
        prefixArray[nums.length-1] = 1;
        for(int i=1, j=nums.length-2;i<nums.length && j >= 0;i++, j--){
            suffixArray[i] = suffixArray[i-1] * nums[i-1];
            prefixArray[j] = prefixArray[j+1] * nums[j+1];
        }
        int[] res = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            res[i] = suffixArray[i] * prefixArray[i];
        }
        return res;
    }
}