class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        List<Integer> tempList = new ArrayList<>();
        int i = 0;
        boolean windowCreated = false;
        for(int j = 0; j< nums.length; j++){
            maxHeap.offer(nums[j]);
            if(j == k-1){
                windowCreated = true;
            }
            if(windowCreated){
                tempList.add(maxHeap.peek());
                maxHeap.remove(nums[i]);
                i++;
            }
        }
        int[] finalList = new int[tempList.size()];
        for(i=0;i<tempList.size();i++){
            finalList[i] = tempList.get(i);
        }
        return finalList;
    }
}
