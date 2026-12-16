class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> Integer.compare(b[0], a[0]));
        int count = 0;
        for(int[] point: points){
            count ++;
            int x = point[0];
            int y = point[1];
            int distance = (x*x) + (y*y);
            maxHeap.offer(new int[]{distance, x, y});
            if(count > k){
                maxHeap.poll();
            }
        }
        int[][] output = new int[maxHeap.size()][2];
        int i=0;
        while(!maxHeap.isEmpty()){
            int[] arr = maxHeap.poll();
            output[i][0] = arr[1];
            output[i][1] = arr[2];
            i++;
        }
        return  output;
    }
}
