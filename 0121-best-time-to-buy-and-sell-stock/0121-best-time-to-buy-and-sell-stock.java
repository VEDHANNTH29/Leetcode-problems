class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
        int left=0;
        int n=prices.length;
        for(int right=1;right<n;right++){
            if(prices[left]>prices[right]){
                left=right;
            }
            else{
                int profit=prices[right]-prices[left];
                max=Math.max(max,profit);
            }
        }
        return max;
    }
}