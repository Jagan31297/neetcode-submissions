class KthLargest {

    private int k;
    private PriorityQueue<Integer> minHeap;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>();
        for(int i:nums){
            this.minHeap.offer(i);
        }
    }
    
    public int add(int val) {
        this.minHeap.offer(val);
        while(minHeap.size() > k){
            minHeap.poll();
        }
        return(minHeap.peek());
    }
}
