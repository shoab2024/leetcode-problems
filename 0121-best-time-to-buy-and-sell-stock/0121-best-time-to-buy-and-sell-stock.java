class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int buy=prices[0];
        int maxp=0;

        for(int i=1; i<n; i++){
            if(prices[i]>buy){
                if(maxp<prices[i]-buy){
                    maxp=prices[i]-buy;
                }
            }
            if(buy>prices[i]){
                buy=prices[i];
            }
        }
        return maxp;
    }
}