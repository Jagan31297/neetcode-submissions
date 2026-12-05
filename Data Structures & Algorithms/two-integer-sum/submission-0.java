class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> diffIndexMap = new HashMap<>();
        int index = 0;
        Integer index2 = 0;
        for(index = 0; index < nums.length; index++){
            int diff = target - nums[index];
            index2 = diffIndexMap.get(diff);
            if(index2 != null &&  index2 != index){
                break;
            }
            diffIndexMap.put(nums[index], index);
        }
        return new int[]{Math.min(index, index2), Math.max(index, index2)};
    }
}
