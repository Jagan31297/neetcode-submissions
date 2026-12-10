class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> finalRes = new ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
            int j=i+1;
            int k=nums.length-1;
            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }
            while(j<k){
                if(nums[i] + nums[j] + nums[k] == 0){
                    finalRes.add(List.of(nums[i], nums[j], nums[k]));
                    k--;
                    j++;
                    while(j<k && (nums[j] == nums[j-1] || nums[k] == nums[k+1])){
                        if(nums[j] == nums[j-1]){
                            j++;
                        }
                        if(nums[k] == nums[k+1]){
                            k--;
                        }
                    }
                }
                else if(nums[i] + nums[j] + nums[k] > 0){
                    k--;
                }
                else{
                    j++;
                }
            }
        }
        return finalRes;
    }
}
