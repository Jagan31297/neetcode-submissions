class Solution {
    public int[] productExceptSelf(int[] nums) {
        int totalProduct = 0;
        int containsZero = 0;
        for(int num: nums){
            if(num != 0){
                totalProduct = totalProduct == 0 ? totalProduct = num : totalProduct * num;
            }
            else{
                containsZero++;
            }
        }
        int[] res = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(containsZero == 1){
                if(nums[i] != 0){
                    res[i] = 0;
                }
                else{
                    res[i] = totalProduct;
                }
            }
            else if(containsZero > 1){
                res[i] = 0;
            }
            else{
                res[i] = totalProduct / nums[i];
            }
        }
        return res;
    }
}  
