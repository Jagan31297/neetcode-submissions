class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        List<Integer> startSequence = new ArrayList<>();
        for(int num:nums){
            set.add(num);
        }
        for(int num: nums){
            if(!set.contains(num-1)){
                startSequence.add(num);
            }
        }
        int maxCount = 1;
        for(int num: startSequence){
            int tempCount = 1;
            int temp = num + 1;
            while(true){
                if(set.contains(temp)){
                    tempCount++;
                    temp++;
                }
                else{
                    break;
                }
            }
            if(tempCount > maxCount){
                maxCount = tempCount;
            }
        }
        return maxCount;
    }
}
