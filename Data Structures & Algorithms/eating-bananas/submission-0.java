class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int pile: piles){
            max = Math.max(max, pile);
        }
        int left = 1;
        int right = max;
        int k = 0;
        while(left <= right){
            int mid = left + (right-left)/2;
            long totalHours = 0;
            for(int pile : piles){
                totalHours += Math.ceil((double) pile/mid);
            }
            if(totalHours <= h){
                k = mid;
                right = mid -1;
            }
            else{
                left = mid + 1;
            }
        }
        return k;
    }
}
