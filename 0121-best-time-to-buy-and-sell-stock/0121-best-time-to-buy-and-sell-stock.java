class Solution {
    public int maxProfit(int[] prices) {
     int minvalue =Integer.MAX_VALUE;
     int maxvalue=0;
     for(int i=0;i<prices.length;i++){
        minvalue=Math.min(minvalue,prices[i]);
        maxvalue=Math.max(maxvalue,prices[i]-minvalue);
     }
     return maxvalue;
    }
}