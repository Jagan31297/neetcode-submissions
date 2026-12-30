class MedianFinder {
    private List<Integer> data;

    public MedianFinder() {
        data = new ArrayList<>();
    }
    
    public void addNum(int num) {
        data.add(num);
        
    }
    
    public double findMedian() {
        int length = data.size();
        data.sort(null);
        int mid = length / 2;
        if(length % 2 == 0){
            return (double) (data.get(mid) + data.get(mid-1)) / 2;
        }
        else{
            return (double) data.get(mid);    
        }
    }
}
