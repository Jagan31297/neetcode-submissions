class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int i = 0;
        int j = 1;
        while(j < prices.length){
            if(prices[i] >= prices[j]){
                i=j;
                j++;
            }
            else{
                int diff = prices[j] - prices[i];
                if(diff > profit){
                    profit = diff;
                }
                j++;
            }
        }
        return profit;
    }
}
