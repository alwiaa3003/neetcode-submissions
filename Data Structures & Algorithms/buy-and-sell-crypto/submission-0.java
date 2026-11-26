class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int cp = prices[0];
        for(int i=1;i<prices.length;i++){
            if(prices[i]>cp){
                int profit = prices[i] - cp;
                max = Math.max(profit,max);
            } else {
                cp = Math.min(cp,prices[i]);
            }
        }
        return max;
    }
}
